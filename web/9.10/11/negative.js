const array = [3, 5, 12, -8, 4, 1]

function findNegative(a) {
	for (let i = 0; i < a.length; i++) {
		if (a[i] < 0)
			return a[i]
	}
}

console.log(findNegative(array))

const negativeNumber = array.find(a => a < 0)
console.log(`negative number: ${negativeNumber}`)
