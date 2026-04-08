Primeiramente pensei que logicamente faz sentido adicionar esse endpoint no Ranking Controller
Então da mesma forma que fiz o projeto foquei em pensar: o que meu endpoint retorna? E parti daí.

ARquivos novos que criei: QuestAvaliadaOutput e Avaliacao
Alterados: 
- EntregaInput.java
- QuestAtribuida.java
- QuestAtribuidaRepository.java
- QuestService.java
- RankingController.java
- RankingService.java

Adicionei o endpoint do Ranking Controller seguindo o modelo que criei no código, vou retornar as N Daily Quests concluídas mais bem avaliadas (quantas o cliente passar no parametro) ordenadas por avaliacao.

Criei o enum de Avaliacao pra facilitar a validação e ordenação

Alterei o RankingService pq é ele que tem o método que o controller chama

Criei a coluna de avaliacao no QuestAtribuida e no DTO de EntregaInput para estampar cada quest com sua avaliação no momento da entrega.

Criei o QuestAvaliadaOutput como DTO de resposta, retornando só os 4 campos pedidos: questId, questDescricao, username e avaliacao.

No QuestService só adicionei a linha que salva a avaliação quando o usuário entrega a quest.

Arquivos alterados:
Está disponivel no commit e o resumo está acima

Documentação do Endpoint: Através do swagger da OpenAPI fica bem bom de ver, além do código ser bem legível e documental.

