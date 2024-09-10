function changeStylesheet(filename) {
    var stylesheet = document.getElementById("stylesheet");
    var changeBackBtn = document.getElementById("changeBackBtn");
    stylesheet.href = filename;
    if (filename === "akadalymentes.css") {
        changeBackBtn.style.display = "inline-block";
        defaulStylesheet.style.display ="none";
        localStorage.setItem('alternateActive', 'true');

    } else {
        changeBackBtn.style.display = "none";
        defaulStylesheet.style.display = "inline-block";
        localStorage.setItem('alternateActive', 'false');
    }
}

document.addEventListener("DOMContentLoaded", function() {
    const alternateActive = localStorage.getItem('alternateActive');
    if (alternateActive === 'true') {
        changeStylesheet('akadalymentes.css');
    }
});


function openModal(imageUrl) {
    var modal = document.getElementById("modal");
    var modalImage = document.getElementById("modalImage");

    modal.style.display = "block";
    modalImage.src = imageUrl;
}

function closeModal() {
var modal = document.getElementById("modal");
modal.style.display = "none";
}