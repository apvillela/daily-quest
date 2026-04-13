import { useState } from "react"
import { signInWithGoogle, signInWithEmail, signUpWithEmail } from "../firebase"
import { useAuth } from "../auth-context"

export default function Login() {
  const { error: authError } = useAuth()
  const [mode, setMode] = useState<"signin" | "signup">("signin")
  const [email, setEmail] = useState("")
  const [password, setPassword] = useState("")
  const [error, setError] = useState("")
  const [loading, setLoading] = useState(false)

  const handleGoogle = async () => {
    setError("")
    setLoading(true)
    try {
      await signInWithGoogle()
    } catch (e: any) {
      setError(e.message || "Failed to sign in with Google")
    }
    setLoading(false)
  }

  const handleEmail = async (e: React.FormEvent) => {
    e.preventDefault()
    setError("")
    setLoading(true)
    try {
      if (mode === "signup") {
        await signUpWithEmail(email, password)
      } else {
        await signInWithEmail(email, password)
      }
    } catch (err: any) {
      setError(err.message || "Authentication failed")
    }
    setLoading(false)
  }

  return (
    <div className="min-h-screen flex items-center justify-center px-4">
      <div className="scroll-card w-full max-w-md">
        <div className="px-8 py-8 text-center">
          {/* Header */}
          <div className="mb-8">
            <svg className="mx-auto mb-3" width="56" height="66" viewBox="0 0 100 120" fill="none" xmlns="http://www.w3.org/2000/svg">
              <path d="M50 5 L5 35 L5 75 Q5 110 50 115 Q95 110 95 75 L95 35 Z" fill="#3a2218" stroke="#c9a84c" strokeWidth="3"/>
              <path d="M50 15 L15 40 L15 72 Q15 100 50 105 Q85 100 85 72 L85 40 Z" fill="#5a3a28"/>
              <path d="M50 30 L35 55 L50 48 L65 55 Z" fill="#c9a84c"/>
              <path d="M50 48 L35 55 L42 80 L50 68 L58 80 L65 55 Z" fill="#c9a84c"/>
            </svg>
            <h1 className="font-medieval text-3xl text-ink tracking-wide mb-2">
              Daily Quest
            </h1>
            <p className="font-manuscript text-ink-light italic">
              Embark on thy daily adventure
            </p>
          </div>

          {/* Google Sign-In */}
          <button
            onClick={handleGoogle}
            disabled={loading}
            className="btn-wood w-full mb-4 flex items-center justify-center gap-2"
          >
            <svg width="18" height="18" viewBox="0 0 24 24">
              <path fill="#f4e4c1" d="M22.56 12.25c0-.78-.07-1.53-.2-2.25H12v4.26h5.92a5.06 5.06 0 0 1-2.2 3.32v2.77h3.57c2.08-1.92 3.28-4.74 3.28-8.1z"/>
              <path fill="#c9a84c" d="M12 23c2.97 0 5.46-.98 7.28-2.66l-3.57-2.77c-.98.66-2.23 1.06-3.71 1.06-2.86 0-5.29-1.93-6.16-4.53H2.18v2.84C3.99 20.53 7.7 23 12 23z"/>
              <path fill="#e8c84c" d="M5.84 14.09c-.22-.66-.35-1.36-.35-2.09s.13-1.43.35-2.09V7.07H2.18C1.43 8.55 1 10.22 1 12s.43 3.45 1.18 4.93l2.85-2.22.81-.62z"/>
              <path fill="#8b1a1a" d="M12 5.38c1.62 0 3.06.56 4.21 1.64l3.15-3.15C17.45 2.09 14.97 1 12 1 7.7 1 3.99 3.47 2.18 7.07l3.66 2.84c.87-2.6 3.3-4.53 6.16-4.53z"/>
            </svg>
            Sign in with Google
          </button>

          {/* Divider */}
          <div className="flex items-center gap-3 my-5">
            <div className="flex-1 h-px bg-gold/30" />
            <span className="text-ink-light/50 text-sm font-manuscript">or by email</span>
            <div className="flex-1 h-px bg-gold/30" />
          </div>

          {/* Email Form */}
          <form onSubmit={handleEmail} className="space-y-3">
            <input
              type="email"
              placeholder="thy@email.com"
              value={email}
              onChange={(e) => setEmail(e.target.value)}
              required
              className="input-parchment w-full"
            />
            <input
              type="password"
              placeholder="Secret passphrase"
              value={password}
              onChange={(e) => setPassword(e.target.value)}
              required
              minLength={6}
              className="input-parchment w-full"
            />
            <button type="submit" disabled={loading} className="btn-wood w-full">
              {mode === "signin" ? "Enter the Realm" : "Forge New Identity"}
            </button>
          </form>

          {/* Toggle */}
          <p className="mt-4 text-sm text-ink-light font-serif">
            {mode === "signin" ? "New adventurer?" : "Already have an identity?"}{" "}
            <button
              type="button"
              onClick={() => setMode(mode === "signin" ? "signup" : "signin")}
              className="text-gold hover:text-gold-bright font-bold cursor-pointer underline bg-transparent border-none font-serif text-sm"
            >
              {mode === "signin" ? "Create Account" : "Sign In"}
            </button>
          </p>

          {/* Errors */}
          {(error || authError) && (
            <p className="mt-4 text-blood text-sm font-serif bg-blood/10 px-3 py-2 rounded">
              {error || authError}
            </p>
          )}
        </div>
      </div>
    </div>
  )
}
