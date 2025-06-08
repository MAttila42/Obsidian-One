import { useDispatch, useSelector } from "react-redux";
import {
  roll, select,
  selectDices, selectSelected, selectFlipped
} from './state/gameSlice'
import './App.css'

function App() {
  const dispatch = useDispatch()
  const dices = useSelector(selectDices)
  const selected = useSelector(selectSelected)
  const flipped = useSelector(selectFlipped)

  const numbers = []
  for (let i = 1; i <= 10; i++)
    numbers.push(i);

  return (
    <>
      <div className="jatekter">
        <h1>Shut the Box</h1>

        <div className="dobozok">
          {numbers.map((number) => {
            let cn = 'doboz'
            if (selected.some(num => num === number))
              cn += ' kivalasztva'
            else if (flipped.some(num => num === number))
              cn += ' leforditva'

            return (
              <div
                className={cn}
                key={number}
                onClick={(() => dispatch(select(number)))}
              >
                {number}
              </div>
            )
          })}
          {/* <div className="doboz leforditva">2</div>
          <div className="doboz kivalasztva">3</div>
          <div className="doboz">...</div> */}
        </div>

        <div className="kockak-terulet">
          {dices.map((dice, key) => (
            <div className="kocka" id="kocka1" key={key}>{dice}</div>
          ))}
        </div>

        <div className="allas">
          <p>Kockák összege: <span id="kockakOsszege">
            {dices.length >= 2 ? dices[0] + dices[1] : '-'}
          </span></p>
        </div>

        <button
          id="dobasGomb"
          onClick={() => dispatch(roll())}
        >
          Kockadobás
        </button>
        <button id="vegeGomb">Játék vége</button>

        <div className="tortenet">
          <p>Eddigi eredmények: 1,2,3</p>
        </div>
      </div>
    </>
  )
}

export default App
