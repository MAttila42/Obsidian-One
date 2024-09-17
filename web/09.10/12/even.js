const array = [3, 5, 12, -8, 4, 1]

function countEven(a) {
	let b = 0
	for (const c of a)
		if (c % 2 == 0)
			b++
	return b
}

console.log(countEven(array))

console.log(`even numbers: ${array.reduce((a, b) => a + (b % 2 == 0 ? 1 : 0), 0)}`)
console.log(`even numbers: ${array.filter(a => a % 2 == 0).length}`)
