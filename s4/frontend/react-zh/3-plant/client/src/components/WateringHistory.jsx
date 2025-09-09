import React from 'react'
import { Trash } from 'lucide-react'

const WateringHistory = ({ plant, wateringHistory, removeWatering }) => {
    if (!plant) {
        return <div>No plant selected</div>
    }

    const deleteWatering = async (wateringId) => {
        await fetch(`http://localhost:3030/waterings/${wateringId}`, { method: 'DELETE' })
        removeWatering(wateringId)
    }

    return (
        <div className="bg-base-200">
            <ul className="list bg-base-200 rounded-box">

                <li className="p-4 pb-2 text-xs tracking-wide opacity-60">Watering History</li>
                {wateringHistory?.data.map((watering, id) => (
                    <li className="list-row" key={id}>
                        <div className="text-4xl font-thin opacity-30 tabular-nums">{id + 1}</div>
                        <div className="list-col-grow">
                            <div>{new Date(watering.lastWateredAt).toLocaleDateString() + ' ' + new Date(watering.lastWateredAt).toLocaleTimeString()}</div>
                            <p className="text-xs list-col-wrap">
                                {watering.notes || 'No notes'}
                            </p>
                        </div>
                        <button className="btn btn-square btn-ghost" onClick={() => deleteWatering(watering.id)}>
                            <Trash className='text-red-900 size-4' />
                        </button>
                    </li>
                ))}

            </ul>
        </div>
    )
}

export default WateringHistory