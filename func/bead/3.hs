module Bead3 where

greatherthan :: (Int, Int) -> (Int, Int) -> Int
greatherthan (x1, y1) (x2, y2) =
  if first > second then
    1
  else if first < second then
    2
  else
    0
  where
    first = x1 + y1
    second = x2 + y2

greather :: (Int, Int) -> (Int, Int) -> (Int, Int) -> Int
greather (x1, y1) (x2, y2) (x3, y3) =
  if first == second && second == third then
    0
  else if first > second then
    if first > third then
      1
    else
      3
  else
    if second > third then
      2
    else
      3
  where
    first = x1 + y1
    second = x2 + y2
    third = x3 + y3
