import { easyLevels, hardLevels } from './levels.js'
import { tiles } from './tiles.js'

let time = 0
let oasises = 0
let rails = 0
let n
const lastTiles = []

export function getTime() {
  return time
}

export function setTime(t) {
  time = t
}

export function startGame() {
  const name = document.querySelector('#nameInput').value
  const board = document.querySelector('#board')

  board.innerHTML = ''
  document.querySelector('#name').textContent = name

  const level = Math.floor(Math.random() * 5)
  const isEasy = document.querySelector('#easy').checked
  if (isEasy)
    n = 5
  else
    n = 7

  for (let i = 0; i < n; i++) {
    const row = document.createElement('div')
    row.style.height = `${(window.innerHeight - 100) / n}px`
    for (let j = 0; j < n; j++) {
      const tile = getLevelTile(isEasy, level, i, j, n)
      row.appendChild(tile)
    }
    board.appendChild(row)
  }
}

export function startTimer() {
  const timer = document.querySelector('#timer')
  timer.textContent = timeToString(time)
  const interval = setInterval(() => {
    time++
    timer.textContent = timeToString(time)
  }, 1000)
  return interval
}

export function loadListeners() {
  const tiles = document.querySelectorAll('img')
  for (const tile of tiles) {
    tile.addEventListener('mousedown', tileClick)
    tile.addEventListener('mouseenter', tileHover)
    tile.addEventListener('contextmenu', e => e.preventDefault())
    tile.setAttribute('draggable', false)
  }
}

function timeToString(time) {
  return `${Math.floor(time / 60).toString().padStart(2, '0')}:${(time % 60).toString().padStart(2, '0')}`
}

function getLevelTile(isEasy, level, x, y, n) {
  const levels = isEasy ? easyLevels : hardLevels
  const tileCode = levels[level][x * n + y]
  const tile = tiles[tileCode[0]]
  const rotation = tileCode[1]

  if (tile === 'oasis')
    oasises++

  const image = document.createElement('img')
  image.addEventListener('mousedown', tileClick)
  image.addEventListener('mouseenter', tileHover)
  image.addEventListener('contextmenu', e => e.preventDefault())
  image.setAttribute('draggable', false)
  image.src = `assets/tiles/${tile}.png`
  image.id = `${tile}-${rotation}-false-${x}-${y}` // type-rotation-rail-x-y
  image.style.width = `${(window.innerHeight - 100) / n}px`
  image.style.transform = `rotate(${rotation * 90}deg)`
  image.style.cursor = 'pointer'

  return image
}

function tileClick(e) {
  if (e.buttons === 1) {
    switchRail(e.target)
    checkSolution()
  }
  else if (e.buttons === 2) {
    removeRail(e.target)
  }
}

function switchRail(tile) {
  const id = tile.id.split('-')
  let type = id[0]
  let rotation = Number.parseInt(id[1])
  const rail = id[2] === 'true'

  if (type === 'straight') {
    if (rotation === 1) {
      rotation = 0
      type = 'curve'
    }
    else {
      rotation++
    }
  }
  else if (type === 'curve') {
    if (rotation === 3) {
      rotation = 0
      type = 'straight'
    }
    else {
      rotation++
    }
  }
  else if (type === 'empty') {
    type = 'straight'
  }

  if (type !== 'oasis') {
    tile.src = `assets/tiles/${type}_rail.png`

    if (!rail)
      rails++
  }

  tile.id = `${type}-${rotation}-true-${id[3]}-${id[4]}`

  if (type === 'straight' || type === 'curve')
    tile.style.transform = `rotate(${rotation * 90}deg)`

  lastTiles.length = 0
  lastTiles.unshift(tile)
}

function tileHover(e) {
  if (e.buttons === 1) {
    placeRail(e.target)
    checkSolution()
  }
  else if (e.buttons === 2) {
    removeRail(e.target)
  }
}

function placeRail(tile) {
  const id = tile.id.split('-')
  let type = id[0]
  let rotation = Number.parseInt(id[1])
  const rail = id[2] === 'true'

  if (type === 'curve' || type === 'empty')
    type = 'straight'
  if (type !== 'oasis') {
    tile.src = `assets/tiles/${type}_rail.png`

    if (!rail)
      rails++
  }

  lastTiles.unshift(tile)
  lastTiles.length = 3

  if (lastTiles[1]) {
    const [x1, y1] = getCoords(lastTiles[0])
    const [x2, y2] = getCoords(lastTiles[1])

    if (x1 === x2) {
      rotation = 1
    }
    else if (y1 === y2) {
      rotation = 0
    }
  }

  if (type === 'straight')
    tile.style.transform = `rotate(${rotation * 90}deg)`
  tile.id = `${type}-${rotation}-true-${id[3]}-${id[4]}`

  updateLastTile()
}

function removeRail(tile) {
  const id = tile.id.split('-')
  let type = id[0]
  const rail = id[2] === 'true'

  if (type === 'straight' || type === 'curve')
    type = 'empty'

  if (rail)
    rails--

  tile.src = `assets/tiles/${type}.png`
  tile.id = `${type}-${id[1]}-false-${id[3]}-${id[4]}`
}

function updateLastTile() {
  if (!lastTiles[2])
    return

  const tile = lastTiles[1]
  const id = tile.id.split('-')
  let type = id[0]
  let rotation = Number.parseInt(id[1])

  if (type !== 'straight' && type !== 'curve')
    return

  const [x1, y1] = getCoords(lastTiles[0])
  const [x2, y2] = getCoords(lastTiles[1])
  const [x3, y3] = getCoords(lastTiles[2])

  type = 'straight'
  if (x1 === x2 && x2 === x3) {
    rotation = 1
  }
  else if (y1 === y2 && y2 === y3) {
    rotation = 0
  }
  else {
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
  }

  if (type !== 'oasis')
    tile.src = `assets/tiles/${type}_rail.png`
  tile.id = `${type}-${rotation}-true-${id[3]}-${id[4]}`
  tile.style.transform = `rotate(${rotation * 90}deg)`
}

function getCoords(tile) {
  const id = tile.id.split('-')
  return [id[3], id[4]]
}

function checkSolution() {
  if (rails !== n * n - oasises)
    return

  const board = document.querySelector('#board')
  const tiles = board.querySelectorAll('img')
}
