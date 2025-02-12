const navElement = document.querySelector('#mainNav')

window.addEventListener('scroll', _.throttle(() =>
  navElement.classList.toggle('navbar-scrolled', window.scrollY > 200),
  100))

const observer = new IntersectionObserver((entries) => {
  entries
    .filter((entry) => entry.isIntersecting)
    .forEach((entry) => {
      const animation = entry.target.dataset.scrollAnimation;
      entry.target.classList.add('animate__animated', `animate__${animation}`)
    })
}, {
  threshold: 1.0,
})

document.querySelectorAll('[data-scroll]').forEach((element) => {
  observer.observe(element)
})
