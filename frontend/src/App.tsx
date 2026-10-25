import { useEffect, useMemo, useState } from 'react'
import './App.css'

type Torneo = {
  idTorneo: number
  name: string
  startDate: string
  finishDate: string | null
  status: string
}

type Equipo = {
  idEquipo: number
  name: string
  tag: string
  logoUrl: string
  dateCreation: string
}

type Usuario = {
  idUser: number
  idEquipo: number | null
  username: string
  email: string
  eloPeak: string
  hs: number
  mainRol: string
}

type Partida = {
  idMatch: number
  idTorneo: number | null
  idEquipoA: number | null
  idEquipoB: number | null
  map: string
  pointsA: number
  pointsB: number
  status: string
  bracketRound: string
}

const apiBase =
  (import.meta as ImportMeta & { env?: { VITE_API_URL?: string } }).env?.VITE_API_URL ?? '/api'

async function getData<T>(resource: string): Promise<T> {
  const response = await fetch(`${apiBase}/datos/${resource}`)
  if (!response.ok) {
    throw new Error(`No se pudo cargar ${resource} (${response.status})`)
  }
  return response.json() as Promise<T>
}

function formatDate(date: string | null) {
  if (!date) return 'Por definir'
  return new Intl.DateTimeFormat('es-ES', {
    day: '2-digit',
    month: 'short',
    year: 'numeric',
  }).format(new Date(`${date}T00:00:00`))
}

function statusLabel(status: string) {
  return status.replaceAll('_', ' ').toLowerCase()
}

function App() {
  const [torneos, setTorneos] = useState<Torneo[]>([])
  const [equipos, setEquipos] = useState<Equipo[]>([])
  const [usuarios, setUsuarios] = useState<Usuario[]>([])
  const [partidas, setPartidas] = useState<Partida[]>([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState<string | null>(null)

  const loadTournament = async () => {
    setLoading(true)
    setError(null)
    try {
      const [tournamentData, teamData, playerData, matchData] = await Promise.all([
        getData<Torneo[]>('torneos'),
        getData<Equipo[]>('equipos'),
        getData<Usuario[]>('usuarios'),
        getData<Partida[]>('partidas'),
      ])
      setTorneos(tournamentData)
      setEquipos(teamData)
      setUsuarios(playerData)
      setPartidas(matchData)
    } catch (requestError) {
      setError(requestError instanceof Error ? requestError.message : 'Error desconocido')
    } finally {
      setLoading(false)
    }
  }

  useEffect(() => {
    void loadTournament()
  }, [])

  const activeTournament = torneos.find((tournament) => tournament.status === 'EN_CURSO') ?? torneos[0]
  const teamById = useMemo(
    () => new Map(equipos.map((team) => [team.idEquipo, team])),
    [equipos],
  )
  const tournamentMatches = activeTournament
    ? partidas.filter((match) => match.idTorneo === activeTournament.idTorneo)
    : partidas
  const activeMatches = tournamentMatches.filter((match) => match.status === 'EN_JUEGO')
  const finishedMatches = tournamentMatches.filter((match) => match.status === 'FINALIZADO')
  const featuredPlayers = [...usuarios].sort((first, second) => second.hs - first.hs).slice(0, 6)

  if (loading) {
    return (
      <main className="loading-screen">
        <div className="loader" />
        <p>Cargando datos del torneo...</p>
      </main>
    )
  }

  if (error) {
    return (
      <main className="error-screen">
        <span className="eyebrow">CONEXIÓN CON EL BACKEND</span>
        <h1>No pudimos cargar el torneo</h1>
        <p>{error}. Comprueba que el backend esté levantado en el puerto 8080.</p>
        <button className="primary-button" onClick={() => void loadTournament()}>
          Reintentar
        </button>
      </main>
    )
  }

  return (
    <main className="app-shell">
      <header className="topbar">
        <a className="brand" href="/">
          <span className="brand-mark">E</span>
          <span>ECoyuumi<span className="brand-dot">.</span></span>
        </a>
        <nav>
          <a className="active-link" href="#overview">Torneo</a>
          <a href="#matches">Partidas</a>
          <a href="#teams">Equipos</a>
        </nav>
        <button className="refresh-button" onClick={() => void loadTournament()} aria-label="Actualizar datos">
          ↻ <span>Actualizar</span>
        </button>
      </header>

      <section className="hero-section" id="overview">
        <div className="hero-copy">
          <span className="eyebrow">VISTA GENERAL · TEMPORADA 2026</span>
          <h1>{activeTournament?.name ?? 'Circuito EcoYuumi'}</h1>
          <p className="hero-description">
            Sigue en vivo el progreso del torneo, sus equipos participantes y cada enfrentamiento.
          </p>
          <div className="hero-meta">
            <span><i className="live-dot" /> {activeTournament ? statusLabel(activeTournament.status) : 'Sin estado'}</span>
            <span>{formatDate(activeTournament?.startDate ?? null)} — {formatDate(activeTournament?.finishDate ?? null)}</span>
          </div>
        </div>
        <div className="hero-emblem" aria-hidden="true">
          <span>EU</span>
          <div className="orbit orbit-one" />
          <div className="orbit orbit-two" />
        </div>
      </section>

      <section className="stats-grid" aria-label="Resumen del torneo">
        <article className="stat-card accent-card">
          <span className="stat-label">Partidas en vivo</span>
          <strong>{activeMatches.length.toString().padStart(2, '0')}</strong>
          <span className="stat-note">ahora mismo</span>
        </article>
        <article className="stat-card">
          <span className="stat-label">Equipos</span>
          <strong>{equipos.length.toString().padStart(2, '0')}</strong>
          <span className="stat-note">participantes</span>
        </article>
        <article className="stat-card">
          <span className="stat-label">Jugadores</span>
          <strong>{usuarios.length.toString().padStart(2, '0')}</strong>
          <span className="stat-note">registrados</span>
        </article>
        <article className="stat-card">
          <span className="stat-label">Completadas</span>
          <strong>{finishedMatches.length.toString().padStart(2, '0')}</strong>
          <span className="stat-note">partidas finalizadas</span>
        </article>
      </section>

      <section className="content-section" id="matches">
        <div className="section-heading">
          <div>
            <span className="eyebrow">COMPETENCIA</span>
            <h2>Partidas del torneo</h2>
          </div>
          <span className="section-count">{tournamentMatches.length} enfrentamientos</span>
        </div>
        <div className="matches-list">
          {tournamentMatches.map((match) => {
            const teamA = teamById.get(match.idEquipoA ?? 0)
            const teamB = teamById.get(match.idEquipoB ?? 0)
            const isLive = match.status === 'EN_JUEGO'
            return (
              <article className={`match-card ${isLive ? 'match-live' : ''}`} key={match.idMatch}>
                <div className="match-info">
                  <span className={`match-status ${isLive ? 'status-live' : ''}`}>
                    {isLive && <i className="live-dot" />}
                    {statusLabel(match.status)}
                  </span>
                  <strong>{match.bracketRound}</strong>
                  <span>Mapa · {match.map}</span>
                </div>
                <div className="match-teams">
                  <div className="match-team team-right">
                    <span>{teamA?.name ?? 'Equipo A'}</span>
                    <b>{match.pointsA}</b>
                  </div>
                  <span className="versus">VS</span>
                  <div className="match-team">
                    <b>{match.pointsB}</b>
                    <span>{teamB?.name ?? 'Equipo B'}</span>
                  </div>
                </div>
                <span className="match-id">MATCH {String(match.idMatch).padStart(2, '0')}</span>
              </article>
            )
          })}
        </div>
      </section>

      <section className="content-section" id="teams">
        <div className="section-heading">
          <div>
            <span className="eyebrow">CLASIFICACIÓN</span>
            <h2>Equipos participantes</h2>
          </div>
          <span className="section-count">Roster del torneo</span>
        </div>
        <div className="teams-grid">
          {equipos.map((team, index) => {
            const roster = usuarios.filter((player) => player.idEquipo === team.idEquipo)
            return (
              <article className="team-card" key={team.idEquipo}>
                <div className="team-card-top">
                  <span className="team-rank">0{index + 1}</span>
                  <img
                    src={team.logoUrl}
                    alt=""
                    onError={(event) => {
                      event.currentTarget.style.display = 'none'
                    }}
                  />
                  <span className="team-initials">{team.tag}</span>
                </div>
                <h3>{team.name}</h3>
                <p>{roster.length} jugadores · fundado {formatDate(team.dateCreation)}</p>
                <div className="roster">
                  {roster.map((player) => <span key={player.idUser} title={player.mainRol}>{player.username.split('#')[0]}</span>)}
                </div>
              </article>
            )
          })}
        </div>
      </section>

      <section className="content-section" id="players">
        <div className="section-heading">
          <div>
            <span className="eyebrow">TALENTO</span>
            <h2>Jugadores destacados</h2>
          </div>
          <span className="section-count">Top headshots</span>
        </div>
        <div className="players-table">
          <div className="players-table-head">
            <span>Jugador</span>
            <span>Equipo</span>
            <span>Rol principal</span>
            <span>Elo máximo</span>
            <span>HS</span>
          </div>
          {featuredPlayers.map((player, index) => (
            <div className="player-row" key={player.idUser}>
              <span className="player-name">
                <b>{String(index + 1).padStart(2, '0')}</b>
                <i>{player.username.slice(0, 1).toUpperCase()}</i>
                {player.username.split('#')[0]}
              </span>
              <span className="player-team">{teamById.get(player.idEquipo ?? 0)?.tag ?? '—'}</span>
              <span className="player-role">{player.mainRol}</span>
              <span className="player-elo">{player.eloPeak}</span>
              <strong className="player-hs">{player.hs}</strong>
            </div>
          ))}
        </div>
      </section>

      <footer>
        <span>ECoyuumi <b>///</b> Gestión de torneos</span>
        <span>Datos sincronizados con el backend</span>
      </footer>
    </main>
  )
}

export default App
