export function saveTime(level, name, time) {
  const records = JSON.parse(localStorage.getItem('records')) || []
  const existingRecord = records.find(r => r.level === level && r.name === name)
  if (existingRecord) {
    if (time < existingRecord.time) {
      existingRecord.time = time
    }
  }
  else {
    records.push({ level, name, time })
  }
  records.sort((a, b) => a.time - b.time)
  localStorage.setItem('records', JSON.stringify(records))
}

export function getTimes(level) {
  const allRecords = JSON.parse(localStorage.getItem('records')) || []
  return allRecords.filter(r => r.level === level)
}
