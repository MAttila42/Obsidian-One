class SortableTable extends HTMLTableElement {
  constructor() {
    super()

    this.tableBodyElement = this.querySelector('tbody')
    this.tableHeadElement = this.querySelector('thead')
    this.data = [...this.tableBodyElement.querySelectorAll('tr')]
      .map(tr => [...tr.querySelectorAll('td')]
        .map(td => td.textContent))

    this.tableHeadElement.style.cursor = 'pointer'
    this.tableHeadElement.addEventListener('click', this.onHeaderClick)
  }

  onHeaderClick = (event) => {
    const headerCellElement = event.target.closest('th')
    this.data.sort((a, b) => a[headerCellElement.cellIndex]
      .localeCompare(b[headerCellElement.cellIndex]))
    this.tableBodyElement.innerHTML = this.data.map(row => `
      <tr>
        ${row.map(cell => `<td>${cell}</td>`).join('')}
      </tr>
      `).join('')
  }
}

customElements.define('sortable-table', SortableTable, { extends: 'table' })
