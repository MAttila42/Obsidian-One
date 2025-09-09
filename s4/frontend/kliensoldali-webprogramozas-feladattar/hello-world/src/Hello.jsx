const characters = [
  {
    id: 1,
    name: 'Sally',
    type: 'car',
  },
  {
    id: 2,
    name: 'McQueen',
    type: 'car',
  },
  {
    id: 3,
    name: 'Szulajman',
    type: 'török szultán',
  },
]

// eslint-disable-next-line react/prop-types
const Hello = ({ name, age, children }) => {
  if (name == '')
    return <h1>Who are you?</h1>

  return (
    <>
      <h1>Hello {name}, your age is {age}!</h1>
      <p>How are you today?</p>
      {children}
      <ul>
        {characters
          .filter((c) => c.type === 'car')
          .map((car) => <li key={car.id}>{car.name} - {car.type}</li>)}
      </ul>
    </>
  )
}

export default Hello
