import { NavLink, Outlet } from "react-router-dom"
import { useAuth } from "../auth-context"

const links = [
  { to: "/", label: "Quests" },
  { to: "/scores", label: "Coffers" },
  { to: "/leaderboard", label: "Rankings" },
]

export default function Layout() {
  const { username, logout } = useAuth()

  return (
    <div className="min-h-screen flex flex-col">
      <nav className="wooden-bar px-4 sm:px-6 py-3 flex items-center justify-between">
        <div className="flex items-center gap-6">
          <h1 className="font-medieval text-gold text-xl sm:text-2xl m-0 tracking-wide">
            Daily Quest
          </h1>
          <div className="flex gap-1">
            {links.map((l) => (
              <NavLink
                key={l.to}
                to={l.to}
                end={l.to === "/"}
                className={({ isActive }) =>
                  `font-medieval text-sm sm:text-base px-3 py-1.5 rounded transition-colors ${
                    isActive
                      ? "bg-gold/20 text-gold-bright"
                      : "text-parchment-dark hover:text-gold"
                  }`
                }
              >
                {l.label}
              </NavLink>
            ))}
          </div>
        </div>

        <div className="flex items-center gap-3">
          <span className="text-parchment-dark text-sm font-serif hidden sm:inline">
            ⚔ {username}
          </span>
          <button
            onClick={logout}
            className="text-parchment-dark/60 hover:text-blood text-sm font-serif cursor-pointer transition-colors"
          >
            Leave
          </button>
        </div>
      </nav>

      <main className="flex-1 px-4 sm:px-6 py-6 max-w-3xl mx-auto w-full">
        <Outlet />
      </main>

      <footer className="text-center py-4 border-t-2 border-gold/20">
        <p className="text-ink-light/50 text-sm font-manuscript italic">
          Fortune favors the bold
        </p>
      </footer>
    </div>
  )
}
