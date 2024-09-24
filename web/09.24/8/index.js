let x
let arr = []
let players
const startBtn = document.querySelector('#startBtn')

startBtn.addEventListener('click', setup)

const steps = document.querySelector('#steps')
const currentPlayer = document.querySelector('#currentPlaayer')

const table = document.querySelector('tbody')
table.addEventListener('click', onClick)

let turnedUp = 0
let prevCell
let canPlay = true
function onClick(e) {
	if (e.matches('td') && canPlay && e.target.innerText === '') {
		const row = e.target.closest('tr').rowIndex
		const col = e.target.closest('td').cellIndex
		const cell = table.rows[row].cells[col]

		cell.innerText = arr[row * x + col]
		turnedUp++

		if (turnedUp % 2 === 0) {
			steps.innerText++
			currentPlayer.innerText = steps.innerText % players + 1

			if (cell.innerText != prevCell.innerText) {
				canPlay = true
				cell.innerText = ''
				prevCell.innerText = ''
				// ...
			}

			// ...
		}
	}
}
