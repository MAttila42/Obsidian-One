import { getTime, loadListeners, setTime, startGame, startTimer } from './game.js'

const name = document.querySelector('#nameInput')
let timer

document.querySelector('#load-btn').disabled = !localStorage.getItem('isSaved')
document.querySelector('#start-btn').disabled = !isValid()

document.querySelector('#desc-btn').addEventListener('click', () => {
  const desc = document.querySelector('#desc')
  desc.classList.toggle('hidden')
})

name.addEventListener('input', () => {
  document.querySelector('#start-btn').disabled = !isValid()
})

document.querySelector('#start-btn').addEventListener('click', () => {
  if (isValid()) {
    switchView()
    startGame()
    clearInterval(timer)
    setTime(0)
    timer = startTimer()
  }
})

document.querySelector('#save-btn').addEventListener('click', () => {
  localStorage.setItem('isSaved', 'true')
  localStorage.setItem('name', document.querySelector('#name').textContent)
  localStorage.setItem('time', getTime())
  localStorage.setItem('board', document.querySelector('#board').innerHTML)
  switchView()
})

document.querySelector('#load-btn').addEventListener('click', () => {
  document.querySelector('#name').textContent = localStorage.getItem('name')
  document.querySelector('#board').innerHTML = localStorage.getItem('board')
  switchView()
  loadListeners()
  clearInterval(timer)
  setTime(Number.parseInt(localStorage.getItem('time')))
  timer = startTimer()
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
}
