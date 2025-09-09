class FilterableList extends HTMLUListElement {
  constructor() {
    super()

    this.textInput = document.createElement('input')
    this.textInput.type = 'text'
    this.textInput.addEventListener('input', this.filter)
    this.prepend(this.textInput)

    this.listElements = this.querySelectorAll('li')
  }

  filter = () => {
    const filter = this.textInput.value.toLowerCase()
    for (const li of this.listElements)
      li.hidden = !li.textContent.toLowerCase().includes(filter)
  }
}

customElements.define('filterable-list', FilterableList, { extends: 'ul' })
