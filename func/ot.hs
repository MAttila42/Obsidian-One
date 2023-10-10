{-# OPTIONS_GHC -Wno-unrecognised-pragmas #-}

{-# HLINT ignore "Use infix" #-}

module Ot where

import Data.Char

listgen :: Int -> Int -> [Int]
listgen n m = f n m []
  where
    f n m l
      | n > m = []
      | n == m = l ++ [m]
      | n < m = f (n + 1) m (l ++ [n])

headInt :: [Int] -> Int
headInt (x : _) = x

tailInt :: [Int] -> Int
tailInt (x : xs)
  | null xs = x
  | otherwise = tailInt xs

nullInt :: [Int] -> Bool
nullInt [] = True
nullInt _ = False

isSinglePoint :: [Int] -> Bool
isSinglePoint [_] = True
isSinglePoint _ = False

toUpperFirst :: String -> String
toUpperFirst (x : xs) = toUpper x : xs
toUpperFirst _ = ""

isLetter :: Char -> Bool
isLetter c = elem c (['a' .. 'z'] ++ ['A' .. 'Z'])

isNumber :: Char -> Bool
isNumber c = elem c ['0' .. '9']

-- idk
toUpperString :: String -> String
toUpperString str = f str ""
  where
    f (x : xs) s = f xs (s ++ [toUpper x])
    f [] s = s

--

mountain :: Int -> [Int]
mountain n = [1 .. n] ++ [n - 1, n - 2 .. 1]

divisors :: Int -> [Int]
divisors n = [d | d <- [1 .. n], mod n d == 0]

powersOfTwo :: [Integer]
powersOfTwo = [2 ^ p | p <- [0 ..]]
