import { createContext, useContext, useEffect, useState, type ReactNode } from "react"
import { onAuthStateChanged, type User as FirebaseUser } from "firebase/auth"
import { auth, signOut } from "./firebase"
import { createUser, type ApiError } from "./api"

interface AuthState {
  firebaseUser: FirebaseUser | null
  username: string | null
  loading: boolean
  error: string | null
  logout: () => Promise<void>
}

const AuthContext = createContext<AuthState>({
  firebaseUser: null,
  username: null,
  loading: true,
  error: null,
  logout: async () => {},
})

export const useAuth = () => useContext(AuthContext)

function deriveUsername(email: string): string {
  return email
    .split("@")[0]
    .toLowerCase()
    .replace(/[^a-z0-9_]/g, "_")
    .slice(0, 30)
}

export function AuthProvider({ children }: { children: ReactNode }) {
  const [firebaseUser, setFirebaseUser] = useState<FirebaseUser | null>(null)
  const [username, setUsername] = useState<string | null>(null)
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState<string | null>(null)

  useEffect(() => {
    return onAuthStateChanged(auth, async (user) => {
      setFirebaseUser(user)
      setError(null)

      if (!user) {
        setUsername(null)
        setLoading(false)
        return
      }

      const name = deriveUsername(user.email || user.uid)
      try {
        await createUser(name)
      } catch (e) {
        const apiErr = e as ApiError
        // 409 = user already exists, that's fine
        if (!apiErr.mensagem?.includes("já existe") && !apiErr.mensagem?.includes("ja existe")) {
          setError(apiErr.mensagem || "Falha ao registrar usuário")
          await signOut()
          setLoading(false)
          return
        }
      }

      setUsername(name)
      setLoading(false)
    })
  }, [])

  const logout = async () => {
    await signOut()
    setUsername(null)
  }

  return (
    <AuthContext.Provider value={{ firebaseUser, username, loading, error, logout }}>
      {children}
    </AuthContext.Provider>
  )
}
