import { createSlice } from "@reduxjs/toolkit";

const initialState = {
  selectedNumbers: [],
  flippedNumbers: [],
  dices: [],
  history: [],
}

const gameSlice = createSlice({
  name: "game",
  initialState,
  reducers: {
    roll: (state) => {
      for (let i = 0; i < 2; i++)
        state.dices[i] = Math.floor(Math.random() * 6 + 1)
    },
    select: (state, { payload: number }) => {
      if (state.flippedNumbers.some(num => num === number))
        return

      if (state.selectedNumbers.some(num => num === number))
        state.selectedNumbers.filter(num => num !== number)
      else
        state.selectedNumbers.push(number)

      const diceSum = state.dices[0] + state.dices[1]
      let sum = 0
      for (let num of state.selectedNumbers)
        sum += num

      if (sum === diceSum) {
        state.flippedNumbers = [...state.flippedNumbers, ...state.selectedNumbers]
        state.selectedNumbers = []
      }
    },
  }
})

export default gameSlice

export const { roll, select } = gameSlice.actions

export const selectDices = (state) => state.dices
export const selectSelected = (state) => state.selectedNumbers
export const selectFlipped = (state) => state.flippedNumbers
