import { getLevel, loadListeners, startGame } from './game.js'
import { getTimes } from './leaderboard.js'
import { getTime, startTimer, stopTimer, timeToString } from './utils.js'

const name = document.querySelector('#nameInput')
const diffBtn = document.querySelector('#difficulty')
let difficulty = 'easy'

document.querySelector('#load-btn').disabled = !localStorage.getItem('isSaved')
document.querySelector('#start-btn').disabled = !isValid()

diffBtn.addEventListener('click', () => {
  if (difficulty === 'easy') {
    difficulty = 'hard'
    diffBtn.style.transform = 'rotate(0)'
  }
  else {
    difficulty = 'easy'
    diffBtn.style.transform = 'rotate(180deg)'
  }
})

document.querySelector('#desc-btn').addEventListener('click', () => {
  const desc = document.querySelector('#desc')
  desc.classList.toggle('hidden')
})

name.addEventListener('input', () => {
  document.querySelector('#start-btn').disabled = !isValid()
})

document.querySelector('#start-btn').addEventListener('click', () => {
  if (isValid()) {
    document.querySelector('#over-btns').classList.add('hidden')
    document.querySelector('#save-btn').classList.remove('hidden')
    switchView()
    startGame(difficulty === 'easy')
    startTimer()
  }
})

document.querySelector('#save-btn').addEventListener('click', () => {
  localStorage.setItem('isSaved', 'true')
  localStorage.setItem('name', document.querySelector('#name').textContent)
  localStorage.setItem('time', getTime())
  localStorage.setItem('board', document.querySelector('#board').innerHTML)
  switchView()
  stopTimer()
})

document.querySelector('#load-btn').addEventListener('click', () => {
  document.querySelector('#name').textContent = localStorage.getItem('name')
  document.querySelector('#board').innerHTML = localStorage.getItem('board')
  document.querySelector('#over-btns').classList.add('hidden')
  document.querySelector('#save-btn').classList.remove('hidden')
  switchView()
  loadListeners()
  startTimer(Number.parseInt(localStorage.getItem('time')))
})

document.querySelector('#lb-btn').addEventListener('click', () => {
  const lb = document.querySelector('#leaderboard')
  lb.innerHTML = ''
  getTimes(getLevel()).forEach((r) => {
    const li = document.createElement('li')
    li.textContent = `${r.name}: ${timeToString(r.time)}`
    li.style.fontSize = '1.5rem'
    lb.appendChild(li)
  })
  lb.classList.toggle('hidden')
})

document.querySelector('#back-btn').addEventListener('click', () => {
  const lb = document.querySelector('#leaderboard')
  lb.classList.add('hidden')
  switchView()
})

function isValid() {
  return name.value !== ''
}

function switchView() {
  const menu = document.querySelector('#menu')
  const game = document.querySelector('#game')
  menu.classList.toggle('hidden')
  menu.classList.toggle('flex')
  game.classList.toggle('hidden')
  document.querySelector('#load-btn').disabled = !localStorage.getItem('isSaved')
}
