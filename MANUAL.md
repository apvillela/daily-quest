# Manual do Daily Quest

## 1. Arquitetura da aplicação


O Daily Quest é uma API REST feita com Spring Boot e Java. Escolhi o padrão em camadas bem clássico:

- Controllers — recebem as chamadas HTTP, validam o corpo da requisição com Bean Validation (`@Valid`) e retornam JSON ou texto simples.
- Services — concentram a regra de negócio: sortear quest, atualizar nível do usuário, somar pontos, impedir duplicação dousername, etc.
- Repositories — camada que conecta e se comunica com o banco via Spring Data JPA; quase não há SQL na mão.

Além disso `GlobalExceptionHandler` traduz exceções e erros de validação para respostas JSON padronizadas (`ApiError`), para o cliente não depender de mensagens soltas no corpo sem estrutura nem receber um traceback gigantesco.

### Persistência e ambiente

O banco escolhido foi o H2 em memória com Hibernate criando as tabelas na subida (`ddl-auto=create-drop`). Isso facilita desenvolvimento e demonstração: não precisa instalar nada local para rodar o projeto. O console web do H2 fica em `/h2-console` (útil para inspecionar dados durante os testes).

Porta: por padrão a URL base da API fica em `http://localhost:8080` e o swagger em `http://localhost:8080/swagger-ui/`

### Por que essa arquitetura?

Separei controller / service / repository porque é um dos mais famosos, testados e utilizados. Fica fácil testar a regra de negócio e fica tudo bem dividido modularizado e fácil de editar/replicar. O tratamento global de erros evita repetir `try/catch` em todo controller e mantém as respostas de erro consistentes para quem consome a API. Usando Controller Service e Repository alcançamos uma simplicidade e legibilidade imbativeis.

---

## 2. Modelo de dados adotado

Montei o modelo pensando em quem é o usuário, em qual contexto ele joga, quais quests existem e como acompanhar entregas e pontos. Usei chaves estrangeiras e entidades relacionadas porque o JPA junta bem as tabelas em consultas e o código fica legível — por exemplo, buscar pontuação “do usuário X no contexto Y” é super facil de "joinar" usando linguagem quase natural ao inves de realmente JOINS .

### Campos das tabelas (mapeamento das entidades JPA)

**`usuarios`** — entidade `User`

- `id` — `Long`, chave primária gerada
- `username` — `String`, único, obrigatório
- `nivel` — enum `NivelQuest` (`FACIL`, `MEDIO`, `DIFICIL`), padrão `FACIL`
- `sequenciaCompletadas` — `int`, obrigatório, começa em 0
- `sequenciaNaoCumpridas` — `int`, obrigatório, começa em 0

**`contextos`** — entidade `Contexto`

- `id` — `Long`, PK
- `nome` — `String`, único, obrigatório
- `isIndividual` — `Boolean`, obrigatório (define se o contexto entra em ranking coletivo ou não)

**`quests`** — entidade `DailyQuest`

- `id` — `Long`, PK
- `descricao` — `String`, obrigatório
- `nivel` — enum `NivelQuest`, obrigatório
- `isExclusiva` — `Boolean`, obrigatório
- `contexto_id` — FK para `contextos` (`@JoinColumn` na entidade: relação `ManyToOne` com `Contexto`)

**`quests_atribuidas`** — entidade `QuestAtribuida`

- `id` — `Long`, PK
- `user_id` — FK obrigatória para `usuarios`
- `quest_id` — FK obrigatória para `quests`
- `completada` — `Boolean`, pode ficar `null` até o usuário chamar a entrega

**`pontuacoes_contexto`** — entidade `PontuacaoContexto`

- `id` — `Long`, PK
- `user_id` — FK obrigatória para `usuarios`
- `contexto_id` — FK obrigatória para `contextos`
- `pontos` — `int`, obrigatório, padrão 0

### Relacionamentos importantes

- User ↔ Contexto não é direto e passa por `PontuacaoContexto` (pontos por par usuário-contexto) e por `DailyQuest` / `QuestAtribuida` (quests pertencem a um contexto; atribuições ligam usuário à quest).
- DailyQuest tem `ManyToOne` em Contexto: toda quest nasce dentro de um contexto.
- QuestAtribuida liga User e DailyQuest e carrega o estado da entrega (`completada` nulo até o usuário enviar a entrega).

### Níveis e pontos

O enum `NivelQuest` guarda também quantos pontos vale cada nível (100, 200, 300). O usuário sobe ou desce nível conforme sequências de acertos e falhas na entrega — a lógica está na própria entidade User (`registrarQuestCompletada` / `registrarQuestNaoCumprida`).

---

## 3. API

Base: `http://localhost:8080`. Nos POST/PATCH com corpo é usado `Content-Type: application/json`.

Quando dá erro, o corpo é `ApiError`:

```json
{ "mensagem": "...", "erros": [] }
```

(`erros` às vezes vem com itens se for validação de campo.)

---

**POST** `/contexto/criar-contexto`

- **Body:** `nome` (string, obrigatório), `isIndividual` (boolean, obrigatório)
- **200:** texto — `Contexto criado com sucesso`
- **400:** ApiError — validação ou JSON inválido
- **409:** ApiError — ex.: `Esse contexto já existe`

---

**POST** `/user/criar-usuario`

- **Body:** `username` (string, obrigatório)
- **200:** texto — `Usuário criado com sucesso`
- **400:** ApiError
- **409:** ApiError — ex.: `Esse username já existe`

---

**GET** `/user/{username}/pontuacao/{contextoNome}`

- **Path:** `username`, `contextoNome`
- **200:** JSON `PontuacaoContexto` (id, pontos, user, contexto, etc.)
- **404:** ApiError — usuário ou contexto não encontrado
- **422:** ApiError — ex.: `Usuário não possui pontuação neste contexto`

---

**GET** `/user/{username}/pontuacao`

- **Path:** `username`
- **200:** array de `PontuacaoContexto`
- **404:** ApiError — `Usuário não encontrado`

---

**POST** `/quest/criar-quest`

- **Body:** `descricao` (string), `nivel` (enum: FACIL, MEDIO, DIFICIL), `isExclusiva` (boolean), `contextoNome` (string) — tudo obrigatório
- **200:** texto — `Quest criada com sucesso`
- **400:** ApiError
- **404:** ApiError — `Contexto não encontrado`

---

**GET** `/quest/{username}/get-daily-quest/{contextoNome}`

- **Path:** `username`, `contextoNome`
- **200:** JSON `DailyQuest`
- **404:** ApiError
- **422:** ApiError — ex.: `Nenhuma quest disponível para este nível e contexto`

---

**GET** `/quest/get-all-quests`

- **200:** array de `DailyQuest`
- (sem parâmetros)

---

**PATCH** `/quest/entregar-quest`

- **Body:** `username` (string), `questId` (integer/long), `completada` (boolean) — obrigatórios
- **200:** texto — `Quest entregue com sucesso`
- **400:** ApiError
- **404:** ApiError — usuário ou quest não encontrados
- **409:** ApiError — ex.: `Quest já foi entregue`
- **422:** ApiError — ex.: `Quest não foi atribuída a este usuário`

---

**GET** `/ranking/{contextoNome}`

- **Path:** `contextoNome`
- **200:** array de `PontuacaoContexto` (ordenado por pontos, maior primeiro)
- **404:** ApiError — `Contexto não encontrado`
- **422:** ApiError — `Contextos individuais não possuem ranking`

---

**Resumo dos códigos** (o que mais aparece): **400** validação/JSON ruim, **404** não encontrado, **409** conflito (já existe / já entregue), **422** regra de negócio, **500** erro genérico no servidor.

---

