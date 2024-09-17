let num = 0

const text = document.querySelector('#num')
const addBtn = document.querySelector('#add')
const subtractBtn = document.querySelector('#subtract')

const min = 0
const max = 5000000

const delay = 800
const rate = 100
let delayTimer
let rateTimer

addBtn.addEventListener('click', add)
subtractBtn.addEventListener('click', subtract)

function add() {
	text.value = ++num
	updateDisable()
}

function subtract() {
	text.value = --num
	updateDisable()
}

updateDisable()
function updateDisable() {
	addBtn.disabled = (num === max)
	subtractBtn.disabled = (num === min)
	if ((num === min) || (num === max))
		killTimer()
}

addBtn.addEventListener('mouseover', () => {
	delayTimer = setTimeout(() => {
		rateTimer = setInterval(add, rate) // (max(rate--, 1))
	}, delay)
})
addBtn.addEventListener('mouseout', () => {
	// rate = 100
	killTimer()
})

subtractBtn.addEventListener('mouseover', () => {
	delayTimer = setTimeout(() => {
		rateTimer = setInterval(subtract, rate) // (max(rate--, 1))
	}, delay)
})
subtractBtn.addEventListener('mouseout', () => {
	// rate = 100
	killTimer()
})

function killTimer() {
	clearTimeout(delayTimer)
	clearInterval(rateTimer)
}
