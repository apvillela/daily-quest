const API = import.meta.env.VITE_API_URL ?? "/api"

export interface User {
  id: number
  username: string
  nivel: "FACIL" | "MEDIO" | "DIFICIL"
  sequenciaCompletadas: number
  sequenciaNaoCumpridas: number
}

export interface Contexto {
  id: number
  nome: string
  isIndividual: boolean
}

export interface DailyQuest {
  id: number
  descricao: string
  nivel: "FACIL" | "MEDIO" | "DIFICIL"
  isExclusiva: boolean
  contexto: Contexto
}

export interface PontuacaoContexto {
  id: number
  user: User
  contexto: Contexto
  pontos: number
}

export interface QuestAvaliadaOutput {
  questId: number
  questDescricao: string
  username: string
  avaliacao: Avaliacao
}

export type Avaliacao = "ZERO" | "UM" | "DOIS" | "TRES" | "QUATRO" | "CINCO"

export interface EntregaInput {
  username: string
  questId: number
  completada: boolean
  avaliacao: Avaliacao
}

export interface ApiError {
  mensagem: string
  erros: string[]
}

async function request<T>(method: string, path: string, body?: unknown): Promise<T> {
  const res = await fetch(`${API}${path}`, {
    method,
    headers: body ? { "Content-Type": "application/json" } : {},
    body: body ? JSON.stringify(body) : undefined,
  })
  const text = await res.text()
  if (!res.ok) {
    try {
      throw JSON.parse(text) as ApiError
    } catch (e) {
      if (e && typeof e === "object" && "mensagem" in e) throw e
      throw { mensagem: text || "Erro desconhecido", erros: [] } as ApiError
    }
  }
  try {
    return JSON.parse(text)
  } catch {
    return text as T
  }
}

export const createUser = (username: string) =>
  request<string>("POST", "/user/criar-usuario", { username })

export const getAllUserScores = (username: string) =>
  request<PontuacaoContexto[]>("GET", `/user/${username}/pontuacao`)

export const getDailyQuest = (username: string, contextoNome: string) =>
  request<DailyQuest>("GET", `/quest/${username}/get-daily-quest/${contextoNome}`)

export const submitQuest = (data: EntregaInput) =>
  request<string>("PATCH", "/quest/entregar-quest", data)

export const getRanking = (contextoNome: string) =>
  request<PontuacaoContexto[]>("GET", `/ranking/${contextoNome}`)

export const getTopRatedQuests = (n: number) =>
  request<QuestAvaliadaOutput[]>("GET", `/ranking/melhores-avaliadas/${n}`)
