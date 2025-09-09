const bananaImageElements = document.querySelectorAll('.banana')
const bananaFoundElement = document.querySelector('#BANANA-FOUND')

const observer = new IntersectionObserver((entries) => {
  entries.forEach(observe)
}, {
  threshold: 1,
})

function observe(entry) {
  if (entry.isIntersecting) {
    entry.target.classList.add('target')
    document.body.style.backgroundColor = '#e8ffea'
    bananaFoundElement.classList.remove('hidden')
  } else {
    entry.target.classList.remove('target')
    document.body.style.backgroundColor = ''
    bananaFoundElement.classList.add('hidden')
  }
}

bananaImageElements.forEach((element) => {
  observer.observe(element)
})
