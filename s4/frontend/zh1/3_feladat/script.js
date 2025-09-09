class MinionElement extends HTMLElement {
    constructor() {
        super()
        this.attachShadow({ mode: 'open' })

        const style = document.createElement('style');
        style.textContent = `
            :host {
                text-align: center;
                background: white;
                border-radius: 12px;
                padding: 20px;
                box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
            }
            
            p {
                font-size: 1.2em;
                font-weight: bold;
            }
            
            img {
                max-width: 150px;
            }
        `
        this.shadowRoot.appendChild(style)

        const img = document.createElement('img')
        img.src = this.getAttribute('type') == 'yellow' ? './yellow.png' : './purple.png'
        this.shadowRoot.appendChild(img)

        const p = document.createElement('p')
        p.textContent = this.getAttribute('name')
        p.style.color = this.getAttribute('type') == 'yellow' ? '#e6bf00' : '#6500b3'
        this.shadowRoot.appendChild(p)
    }
}

customElements.define('minion-element', MinionElement)
