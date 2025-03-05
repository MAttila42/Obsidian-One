class BananaInput extends HTMLTextAreaElement {
    constructor() {
        super()

        this.inputValue = ''
        this.addEventListener('input', this.handleInput)
    }


    handleInput() {
        this.inputValue = this.value
        this.updateDisplay()
    }

    updateDisplay() {
        const bananaText = this.inputValue.split('')
            .map((char, i) => {
                if (char == ' ')
                    return ' '
                else if (i == 0 || this.inputValue[i - 1] == ' ')
                    return 'B'
                else if (this.inputValue[i - 1] == "B")
                    return 'a'
                else if (this.inputValue[i - 1] == "a")
                    return 'n'
                else if (this.inputValue[i - 1] == "n")
                    return 'a'
            }).join('')
        this.value = bananaText
    }
}

customElements.define('banana-input', BananaInput, { extends: 'textarea' })
