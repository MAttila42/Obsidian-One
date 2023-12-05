module Tizenketto where

import Distribution.ModuleName (main)

data Day = Mon | Tue | Wed | Thu | Fri | Sat | Sun
  deriving (Eq)

isFirstDayOfWeek :: Day -> Bool
isFirstDayOfWeek = (==) Mon

isWeekend :: Day -> Bool
isWeekend d = d == Sat || d == Sun

data Time = T Int Int
  deriving (Eq, Ord)

instance Show Time where
  show :: Time -> String
  show (T h m) = show h ++ "." ++ show m

showTime :: Time -> String
showTime = show

isEarlier :: Time -> Time -> Bool
isEarlier t1 t2 = t1 < t2

isBetween :: Time -> Time -> Time -> Bool
isBetween t1 t2 t3 = t1 < t2 && t2 < t3 || t1 > t2 && t2 > t3

time :: Int -> Int -> Time
time h m
  | h > 23 || h < 0 = error ("time: invalid hour: " ++ show h)
  | m > 59 || m < 0 = error ("time: invalid minute: " ++ show m)
  | otherwise = T h m

data USTime = AM Int Int | PM Int Int
  deriving (Eq)

instance Show USTime where
  show :: USTime -> String
  show (AM h m) = show h ++ "." ++ show m ++ " am"
  show (PM h m) = show h ++ "." ++ show m ++ " pm"

showUSTime :: USTime -> String
showUSTime = show

usTimeToTime :: USTime -> Time
usTimeToTime (AM h m) = T h m
usTimeToTime (PM h m) = T (h + 12) m
