{-# OPTIONS_GHC -Wno-unrecognised-pragmas #-}

{-# HLINT ignore "Redundant bracket" #-}

module Tizenegy where

data Day = Mon | Tue | Wed | Thu | Fri | Sat | Sun
  deriving (Show)

isWeekend :: Day -> Bool
isWeekend Sat = True
isWeekend Sun = True
isWeekend _ = False

data Calc = Add Int Int | Sub Int Int | Mul Int Int | Div Int Int

calc :: Calc -> Int
calc (Add a b) = a + b
calc (Sub a b) = a - b
calc (Mul a b) = a * b

data Point = Point Double Double
  deriving (Show)

distance :: Point -> Point -> Double
distance (Point x y) (Point x2 y2) = abs (x - x2) + abs (y - y2)

data Pt a = Pt a a
  deriving (Show)

create' :: Int -> Int -> Pt Int
create' x y = (Pt x y)

-- data Maybe x = Nothing | Just x

safeHead :: [a] -> Maybe a
safeHead [] = Nothing
safeHead (x : _) = Just x

data Mb a = Empty | Is a
  deriving (Show)

safeHead' :: [a] -> Mb a
safeHead' [] = Empty
safeHead' (x : _) = Is x

-- data Either e a = Left e | Right a

safeTail :: [a] -> Either String [a]
safeTail [] = Left "No tail - it is empty"
safeTail (_ : xs) = Right xs

data Product = Product String Int Int

data Product' = Product'
  { name :: String,
    numb :: Int,
    value :: Int
  }
  deriving (Eq)

-- vagy akár a deriving sor helyett:
-- instance Eq Product' where
--   product1 == product2 = name product1 == name product2

getPrice :: Product' -> Int
getPrice (Product' _ numb value) = value * numb

getName :: Product' -> String
-- getName p = name p
getName = name

(+++) :: [a] -> [a] -> [a]
(+++) xs ys = foldr (:) ys xs

type Name = String

type SP = (String -> String)

getN :: Name -> String
getN s = s

getSp :: SP -> String -> String
-- getSp fsp s = fsp s
getSp fsp = fsp

-- (putStrLn . show) (1 + 1)
-- putStrLn . show $ 1 + 1
