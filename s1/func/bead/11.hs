module Tizenegy where

data Time = T Int Int
  deriving (Eq, Ord)

showTime :: Time -> String
showTime (T h m) = show h ++ "." ++ show m

eqTime :: Time -> Time -> Bool
eqTime t1 t2 = t1 == t2
