class CommercialItem extends HTMLElement {
  constructor() {
    super()
    this.attachShadow({ mode: 'open' })

    this.shadowRoot.innerHTML = `
    <style>
      :host {
        display: flex;
        flex-direction: column;
        align-items: center;
        margin: 20px;
        padding: 20px;
        border: 1px solid #000;
        border-radius: 10px;
      }
      img {
        width: 100px;
        height: 100px;
        border-radius: 50%;
      }
    </style>`

    const itemPictureImg = document.createElement('img')
    itemPictureImg.src = this.getAttribute('picture')
    this.shadowRoot.appendChild(itemPictureImg)

    const itemNameDiv = document.createElement('div')
    itemNameDiv.textContent = this.getAttribute('name')
    this.shadowRoot.appendChild(itemNameDiv)

    const itemPriceDiv = document.createElement('div')
    itemPriceDiv.textContent = `${this.getAttribute('price')} Ft`
    this.shadowRoot.appendChild(itemPriceDiv)
  }
}

customElements.define('commercial-item', CommercialItem)
