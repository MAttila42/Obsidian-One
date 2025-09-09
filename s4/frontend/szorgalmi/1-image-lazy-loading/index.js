const observer = new IntersectionObserver((entries) => {
  entries
    .filter((entry) => entry.isIntersecting && !entry.target.classList.contains('loaded'))
    .forEach(load)
}, {
  threshold: 0,
})

function load(entry) {
  console.log(entry.target.dataset.src)
  entry.target.src = entry.target.dataset.src
  entry.target.classList.add('loaded')
}

document.querySelectorAll('.lazy-load').forEach((element) => {
  observer.observe(element)
})