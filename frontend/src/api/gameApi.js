const BASE = '/api/game'

async function req(url, method = 'GET', body) {
  const res = await fetch(url, {
    method,
    headers: body ? { 'Content-Type': 'application/json' } : undefined,
    body: body ? JSON.stringify(body) : undefined
  })
  if (!res.ok) throw new Error(`API error ${res.status}`)
  return res.json()
}

export const createGame = (difficulty) => req(BASE, 'POST', { difficulty })
export const getGame = (id) => req(`${BASE}/${id}`)
export const revealCell = (id, row, col) => req(`${BASE}/${id}/reveal`, 'POST', { row, col })
export const flagCell = (id, row, col) => req(`${BASE}/${id}/flag`, 'POST', { row, col })
export const chordCell = (id, row, col) => req(`${BASE}/${id}/chord`, 'POST', { row, col })
