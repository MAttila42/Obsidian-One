import React, { useState } from 'react'

const AddNewWatering = ({ plant, addWatering }) => {

  const [formData, setFormData] = useState({
    date: new Date().toISOString().slice(0, 16),
    notes: `Regular watering for ${plant.name}`
  })

  const onInputChange = (e) => {
    setFormData({ ...formData, [e.target.name]: e.target.value })
  }

  const onSubmit = async (e) => {
    e.preventDefault();
    if (!formData.date || !formData.notes)
      return;

    const response = await fetch(`http://localhost:3030/plants/${plant.id}/waterings`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({
        isWatered: true,
        lastWateredAt: formData.date,
        notes: formData.notes,
      })
    }).then((response) => response.json())

    addWatering(response)
  }

  return (
    <div className="card">
      <div className="card-body">
        <h3 className='p-0 m-0 text-sm italic'>Add New Watering to: </h3>
        <h2 className='p-0 m-0 text-xl font-bold leading-0.75 mb-3'>{plant.name}</h2>
        <form className='flex flex-col gap-1 mt-5' onSubmit={onSubmit}>
          <fieldset className="fieldset ">
            <legend className="p-0 fieldset-legend">Date</legend>
            <input type="datetime-local" className="w-full input" name="date" value={formData.date} onChange={onInputChange} required />
          </fieldset>
          <fieldset className="fieldset">
            <legend className="p-0 fieldset-legend">Notes</legend>
            <input type="text" className="w-full input" name="notes" placeholder="Type here" value={formData.notes} onChange={onInputChange} required />
          </fieldset>
          <button type="submit" className="btn btn-secondary">Add Watering</button>
        </form>
      </div>
    </div >
  )
}

export default AddNewWatering
