import { saveTime } from './leaderboard.js'
import { easyLevels, hardLevels } from './levels.js'
import { tiles } from './tiles.js'
import { calcMiddle, getCoords, getNeighbors, getTime, stopTimer } from './utils.js'

const lastTiles = []
let level

export function getLevel() {
  return level
}

export function startGame(isEasy) {
  const name = document.querySelector('#nameInput').value
  const board = document.querySelector('#board')
  const levelNumber = Math.floor(Math.random() * 5)
  const screen = window.innerHeight < window.innerWidth
    ? window.innerHeight
    : window.innerWidth
  let n

  board.innerHTML = ''
  document.querySelector('#name').textContent = name
  level = `${isEasy ? 'easy' : 'hard'}-${levelNumber}`

  if (isEasy)
    n = 5
  else
    n = 7

  for (let i = 0; i < n; i++) {
    const row = document.createElement('div')
    row.style.height = `${(screen - 80) / n}px`
    for (let j = 0; j < n; j++) {
      const tile = getLevelTile(isEasy, levelNumber, i, j, n)
      row.appendChild(tile)
    }
    board.appendChild(row)
  }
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

function getLevelTile(isEasy, level, x, y, n) {
  const levels = isEasy ? easyLevels : hardLevels
  const tileCode = levels[level][x * n + y]
  const tile = tiles[tileCode[0]]
  const rotation = tileCode[1]

  const screen = window.innerHeight < window.innerWidth
    ? window.innerHeight
    : window.innerWidth

  const image = document.createElement('img')
  image.addEventListener('mousedown', tileClick)
  image.addEventListener('mouseenter', tileHover)
  image.addEventListener('contextmenu', e => e.preventDefault())
  image.setAttribute('draggable', false)
  image.src = `./assets/tiles/${tile}.png`
  image.id = `${tile}-${rotation}-false-${x}-${y}` // type-rotation-rail-x-y
  image.style.width = `${(screen - 80) / n}px`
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

  if (type === 'oasis')
    return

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

  tile.src = `./assets/tiles/${type}_rail.png`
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
  const oldRotation = rotation

  if (type === 'oasis')
    return

  if (type === 'curve' || type === 'empty')
    type = 'straight'
  tile.src = `./assets/tiles/${type}_rail.png`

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

  if (type === 'straight') {
    tile.style.transform = `rotate(${rotation * 90}deg)`
    tile.id = `${type}-${rotation}-true-${id[3]}-${id[4]}`
  }
  else {
    tile.id = `${type}-${oldRotation}-true-${id[3]}-${id[4]}`
  }

  updateLastTile()
}

function removeRail(tile) {
  const id = tile.id.split('-')
  let type = id[0]
  let rotation = Number.parseInt(id[1])

  if (type === 'straight' || type === 'curve') {
    type = 'empty'
    rotation = 0
  }

  tile.src = `./assets/tiles/${type}.png`
  tile.id = `${type}-${rotation}-false-${id[3]}-${id[4]}`
}

function updateLastTile() {
  const tile = lastTiles[1]
  const id = tile.id.split('-')
  const [type, rotation] = calcMiddle(lastTiles)

  if (type !== 'oasis') {
    tile.src = `./assets/tiles/${type}_rail.png`
    tile.id = `${type}-${rotation}-true-${id[3]}-${id[4]}`
    tile.style.transform = `rotate(${rotation * 90}deg)`
  }
}

function checkSolution() {
  const tiles = Array.from(document.querySelectorAll('img'))
  const railTiles = tiles.filter(tile => tile.id.split('-')[2] === 'true')
  const oasisTiles = tiles.filter(tile => tile.id.split('-')[0] === 'oasis')

  if (railTiles.length + oasisTiles.length !== tiles.length)
    return

  let isForward = true
  const railLine = [railTiles[0]]
  while (railLine.length < railTiles.length) {
    const tile = railLine[0]
    const [n1, n2] = getNeighbors(tile)

    if (!n2)
      return

    if (railLine.includes(n1) && railLine.includes(n2))
      return

    if (railLine.length === 1) {
      if (isForward)
        railLine.unshift(n1)
      else
        railLine.unshift(n2)
    }
    else {
      if (n1 === railLine[1]) {
        railLine.unshift(n2)
      }
      else if (n2 === railLine[1]) {
        railLine.unshift(n1)
      }
      else {
        return
      }
    }

    if (railLine.length === railTiles.length) {
      if (isForward)
        railLine.length = 1
      isForward = false
    }
  }

  if (railLine.length !== railTiles.length)
    return

  gameOver()
  saveTime(level, document.querySelector('#nameInput').value, getTime())
}

function gameOver() {
  stopTimer()

  document.querySelector('#save-btn').classList.add('hidden')
  document.querySelector('#over-btns').classList.remove('hidden')

  const board = document.querySelector('#board')
  board.style.position = 'relative'

  const overlay = document.createElement('div')
  overlay.style.display = 'flex'
  overlay.style.position = 'absolute'
  overlay.style.width = '100%'
  overlay.style.height = '100%'
  overlay.style.top = '0'
  overlay.style.left = '0'
  overlay.style.justifyContent = 'center'
  overlay.style.alignItems = 'center'
  overlay.style.textAlign = 'center'
  overlay.style.backgroundColor = '#FFFFFF80'
  board.appendChild(overlay)

  const message = document.createElement('h1')
  message.textContent = 'Nyertél!'
  message.style.fontSize = '4em'
  overlay.appendChild(message)
}
