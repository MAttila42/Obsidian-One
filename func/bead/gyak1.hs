module Gyak1 where

import Data.Char

condAddToList :: (a, Bool) -> [a] -> [a]
condAddToList (x, b) l
  | b = x : l
  | otherwise = l

interval :: Int -> Int -> [Int]
interval a b = [a .. b]

headTail :: [a] -> (a, [a])
headTail (x : xs) = (x, xs)

howMany :: Char -> String -> Int
howMany c s = f c s 0
  where
    f c [] n = 0
    f c (x : xs) n
      | c == x = n + 1 + f c xs n
      | otherwise = n + f c xs n

letterize :: String -> [String]
letterize str = f str []
  where
    f :: String -> [String] -> [String]
    f [x] l = [x] : l
    f (x : xs) l = [x] : f xs l

swapElems :: [[a]] -> [[a]]
swapElems [] = []
swapElems [[]] = [[]]
swapElems ([] : xss) = [] : swapElems xss
swapElems ([x] : xss) = [x] : swapElems xss
swapElems ((x : y : xs) : xss) = (y : x : xs) : swapElems xss

insertAt :: Int -> a -> [a] -> [a]
insertAt i x xs = take i xs ++ x : drop i xs

fromTo :: Int -> Int -> [a] -> [a]
fromTo n m l = drop n (take m l)

runs :: Int -> [a] -> [[a]]
runs n _ | n < 1 = []
runs _ [] = []
runs n l = take n l : runs n (drop n l)

cipher :: String -> String
cipher [] = []
cipher (x : []) = []
cipher (x : y : []) = []
cipher (x : str@(y : z : t))
  | isLetter(x) && isLetter(y) && isDigit(z) = [x, y, z]
  | otherwise = cipher str

merge :: [a] -> [a] -> [a]
merge x [] = x
merge [] y = y
merge (x : xs) (y : ys) = [x, y] ++ merge xs ys

middle :: [a] -> [a]
middle [] = []
middle [x] = []
middle (x : xs) = f xs
  where
    f :: [a] -> [a]
    f [] = []
    f [x] = []
    f (x : xs) = x : f xs
