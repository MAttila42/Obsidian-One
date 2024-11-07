document.querySelector('#desc-btn').addEventListener('click', () => {
  const desc = document.querySelector('#desc')
  desc.classList.toggle('hidden')
})

document.querySelector('#start-btn').addEventListener('click', () => {
  if (!isValid()) {
    return
  }

  switchView()
})

function isValid() {
  return document.querySelector('#name').value !== ''
}

function switchView() {
  const menu = document.querySelector('#menu')
  const game = document.querySelector('#game')
  menu.classList.toggle('hidden')
  menu.classList.toggle('flex')
  game.classList.toggle('hidden')
}
