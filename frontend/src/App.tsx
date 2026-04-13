import { BrowserRouter, Routes, Route } from "react-router-dom"
import { AuthProvider, useAuth } from "./auth-context"
import Layout from "./components/Layout"
import Login from "./pages/Login"
import Dashboard from "./pages/Dashboard"
import Scores from "./pages/Scores"
import Leaderboard from "./pages/Leaderboard"

function AppRoutes() {
  const { username, loading } = useAuth()

  if (loading) {
    return (
      <div className="min-h-screen flex items-center justify-center">
        <div className="text-center">
          <svg
            className="mx-auto mb-4"
            width="48"
            height="56"
            viewBox="0 0 100 120"
            style={{ animation: "spin-slow 3s linear infinite" }}
          >
            <path d="M50 5 L5 35 L5 75 Q5 110 50 115 Q95 110 95 75 L95 35 Z" fill="#3a2218" stroke="#c9a84c" strokeWidth="3"/>
            <path d="M50 15 L15 40 L15 72 Q15 100 50 105 Q85 100 85 72 L85 40 Z" fill="#5a3a28"/>
            <path d="M50 30 L35 55 L50 48 L65 55 Z" fill="#c9a84c"/>
            <path d="M50 48 L35 55 L42 80 L50 68 L58 80 L65 55 Z" fill="#c9a84c"/>
          </svg>
          <p className="font-medieval text-ink-light text-lg">Preparing thy adventure...</p>
        </div>
      </div>
    )
  }

  if (!username) return <Login />

  return (
    <BrowserRouter>
      <Routes>
        <Route element={<Layout />}>
          <Route index element={<Dashboard />} />
          <Route path="scores" element={<Scores />} />
          <Route path="leaderboard" element={<Leaderboard />} />
        </Route>
      </Routes>
    </BrowserRouter>
  )
}

export default function App() {
  return (
    <AuthProvider>
      <AppRoutes />
    </AuthProvider>
  )
}
