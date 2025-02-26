class Carousel extends HTMLElement {
  styleTextContent = `
    ul {
      list-style: none;
      padding: 0;
      margin: 0;
      width: 300px;
      height: 200px;
      overflow: hidden;
      position: relative;
    }

    ul li {
      position: absolute;
      top: 0;
      left: 0;
      width: 300px;
      height: 200px;
    }

    ul li img {
      width: 100%;
      height: 100%;
    }

    .active {
      opacity: 1;
    }

    .hidden {
      opacity: 0;
    }
  `
  activeIndex = 0

  constructor() {
    super()

    this.attachShadow({ mode: 'open' })

    this.ulElement = this.querySelector('ul')
    this.shadowRoot.appendChild(this.ulElement)
    this.imageElements = this.querySelectorAll('li')

    this.styleElement = document.createElement('style')
    this.styleElement.textContent = this.styleTextContent
    this.shadowRoot.appendChild(this.styleElement)

    this.previousButton = document.createElement('button')
    this.previousButton.id = 'previous'
    this.previousButton.textContent = 'Előző kép'
    this.previousButton.addEventListener('click', this.previousImage)
    this.shadowRoot.appendChild(this.previousButton)

    this.nextButton = document.createElement('button')
    this.nextButton.id = 'next'
    this.nextButton.textContent = 'Következő kép'
    this.nextButton.addEventListener('click', this.nextImage)
    this.shadowRoot.appendChild(this.nextButton)

  }

  render = () => {
    this.imageElements.forEach((image, index) => {
      if (index == this.activeIndex) {
        image.classList.add('active')
        image.classList.remove('hidden')
      } else {
        image.classList.remove('active')
        image.classList.add('hidden')
      }
    })
  }

  nextImage = () => {
    this.activeIndex = ++this.activeIndex % this.imageElements.length
    this.render()
  }

  previousImage = () => {
    this.activeIndex = (--this.activeIndex + this.imageElements.length) % this.imageElements.length
    this.render()
  }
}

customElements.define('carousel-images', Carousel)
