function contrastToggle() {
	if (localStorage.getItem("contrast") === "true") {
		localStorage.setItem("contrast", "false");
	} else {
		localStorage.setItem("contrast", "true");
	}

	let element = document.body;
	let button = document.getElementById("contrastButton");

	element.classList.toggle("contrast");

	if (button.innerText === "Akadálymentes nézet") {
		button.innerText = "Normál nézet";
	} else {
		button.innerText = "Akadálymentes nézet";
	}
}

function contrastCheck() {
	if (localStorage.getItem("contrast") === "true") {
		let element = document.body;
		let button = document.getElementById("contrastButton");
		element.classList.toggle("contrast");
		button.innerText = "Normál nézet";
	}
}
