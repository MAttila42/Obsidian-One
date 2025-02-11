const textField = document.querySelector('#text')
const button = document.querySelector('#btn')
const img = document.querySelector('img')

button.addEventListener('click', loadImage)

function loadImage() {
	img.src = textField.value
}
