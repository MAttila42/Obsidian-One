import { useEffect, useState } from 'react'
import PlantCard from './components/PlantCard'
import SelectedPlant from './components/SelectedPlant'
import WateringHistory from './components/WateringHistory'
import AddNewWatering from './components/AddNewWatering'
import p from './data/plants.json'
import wh from './data/waterings.json'
import './App.css'

function App() {
  const [plants, setPlants] = useState(p)
  const [selectedPlantId, setSelectedPlantId] = useState()
  const [isLoading, setIsLoading] = useState(true)
  const [wateringHistory, setWateringHistory] = useState(wh)

  const addWatering = (watering) => {
    const newHistory = { ...wateringHistory }
    newHistory.data.unshift(watering)
    setWateringHistory(newHistory)
    getPlants()
  }

  const removeWatering = (wateringId) => {
    const newHistory = { ...wateringHistory }
    newHistory.data = newHistory.data.filter(watering => watering.id !== wateringId)
    setWateringHistory(newHistory)
  }

  const getPlants = async () => {
    const response = await fetch('http://localhost:3030/plants')
      .then(response => response.json())
    setPlants(response)
  }
  const getHistory = async () => {
    const response = await fetch(`http://localhost:3030/plants/${selectedPlantId}/waterings`)
      .then(response => response.json())
    setWateringHistory(response)
  }

  useEffect(() => {
    getHistory()
    getPlants()
  }, [selectedPlantId])

  const isError = false
  const error = null

  if (isLoading) {
    getPlants()
    setIsLoading(false)
    return <div className="flex items-center justify-center h-screen">Loading plants...</div>
  }

  if (isError) {
    return <div className="flex items-center justify-center h-screen">Error: {error.toString()}</div>
  }

  const selectedPlant = plants.data.find(plant => plant.id === selectedPlantId)

  return (
    <div className="grid w-full grid-cols-1 gap-5 p-5 lg:h-screen md:grid-cols-6 bg-base-300 0 ">
      <div className="grid h-full max-h-[calc(100vh-40px)] lg:grid-cols-2 col-span-2 gap-5 p-5 overflow-y-auto bg-base-200 rounded-xl">
        {plants.data.map(plant => (
          <PlantCard
            key={plant.id}
            plant={plant}
            isSelected={selectedPlantId === plant.id}
            setSelectedPlantId={setSelectedPlantId}
          />
        ))}
      </div>
      <div className="grid h-full col-span-2 grid-rows-6 gap-5  max-h-[calc(100vh-40px)]">
        <div className="row-span-1 bg-base-200 rounded-xl p-10 overflow-hidden bg-[url(/logo.png)] bg-size-[auto_80px] bg-no-repeat  bg-center">
        </div>
        <div className="row-span-5 bg-base-200 rounded-xl">
          <SelectedPlant plant={selectedPlant} />
        </div>
      </div>
      <div className="grid h-full col-span-2 grid-rows-6 gap-5 max-h-[calc(100vh-40px)]">
        <div className="row-span-3 overflow-y-scroll bg-base-200 rounded-xl">
          {selectedPlant &&
            <WateringHistory
              plant={selectedPlant}
              wateringHistory={wateringHistory}
              removeWatering={removeWatering}
            />}
        </div>
        <div className="row-span-3 bg-base-200 rounded-xl">
          {selectedPlant && <AddNewWatering plant={selectedPlant} addWatering={addWatering} />}
        </div>
      </div>
    </div>
  )
}

export default App
