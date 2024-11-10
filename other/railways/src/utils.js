let time = 0
let timer

export function getTime() {
  return time
}

export function startTimer(t) {
  time = t || 0
  const timeDisplay = document.querySelector('#timer')
  timeDisplay.textContent = timeToString(time)
  timer = setInterval(() => {
    time++
    timeDisplay.textContent = timeToString(time)
  }, 1000)
}

export function stopTimer() {
  clearInterval(timer)
}

export function getCoords(tile) {
  const id = tile.id.split('-')
  return [Number.parseInt(id[3]), Number.parseInt(id[4])]
}

export function getNeighbors(tile) {
  const tiles = Array.from(document.querySelectorAll('img'))
  const [x, y] = getCoords(tile)
  const [d1, d2] = getDirections(tile)

  const neighbors = []
  for (const [dx, dy] of [d1, d2]) {
    const neighbor = tiles.find((t) => {
      const [nx, ny] = getCoords(t)
      return nx === x + dx && ny === y + dy
    })

    if (neighbor)
      neighbors.push(neighbor)
  }

  return neighbors
}

export function calcMiddle(lastTiles) {
  const tile = lastTiles[1]
  const id = tile.id.split('-')
  let type = id[0]
  let rotation = Number.parseInt(id[1])

  if (type !== 'straight' && type !== 'curve')
    return [type, rotation]

  const [x1, y1] = getCoords(lastTiles[0])
  const [x2, y2] = getCoords(lastTiles[1])

  type = 'straight'
  if (!lastTiles[2]) {
    if (x1 === x2) {
      rotation = 1
    }
    else if (y1 === y2) {
      rotation = 0
    }
    return [type, rotation]
  }
  const [x3, y3] = getCoords(lastTiles[2])

  if (x1 === x2 && x2 === x3) {
    rotation = 1
    return [type, rotation]
  }
  else if (y1 === y2 && y2 === y3) {
    rotation = 0
    return [type, rotation]
  }

  type = 'curve'
  if (x1 - x3 === 1) {
    if (y1 - y3 === 1) {
      if (x1 === x2)
        rotation = 3
      else
        rotation = 1
    }
    else {
      if (x1 === x2)
        rotation = 2
      else
        rotation = 0
    }
  }
  else {
    if (y1 - y3 === 1) {
      if (x1 === x2)
        rotation = 0
      else
        rotation = 2
    }
    else {
      if (x1 === x2)
        rotation = 1
      else
        rotation = 3
    }
  }

  return [type, rotation]
}

export function timeToString(time) {
  return `${Math.floor(time / 60).toString().padStart(2, '0')}:${(time % 60).toString().padStart(2, '0')}`
}

function getDirections(tile) {
  const [type, rotation] = tile.id.split('-').slice(0, 2)

  if (type === 'straight' || type === 'bridge') {
    if (rotation === '0')
      return [[1, 0], [-1, 0]]
    else
      return [[0, 1], [0, -1]]
  }

  if (type === 'curve' || type === 'mountain') {
    if (rotation === '0')
      return [[1, 0], [0, 1]]
    else if (rotation === '1')
      return [[1, 0], [0, -1]]
    else if (rotation === '2')
      return [[-1, 0], [0, -1]]
    else
      return [[-1, 0], [0, 1]]
  }

  return [[0, 0], [0, 0]]
}
