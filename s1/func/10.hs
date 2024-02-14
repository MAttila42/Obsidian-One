module Tiz where

import Data.List

dropSpaces :: String -> String
dropSpaces = dropWhile (== ' ')

trim :: String -> String
trim = reverse . dropSpaces . reverse . dropSpaces

monogram :: String -> String
monogram str = unwords (map (\c -> head c : ".") (words str))

uniq' :: Ord a => [a] -> [a]
uniq' = map head . group . sort

zipWith' :: (a -> b -> c) -> [a] -> [b] -> [c]
zipWith' f (x : xs) (y : ys) = f x y : zipWith' f xs ys
zipWith' _ _ _ = []

dotProduct :: Num a => [a] -> [a] -> a
dotProduct l1 l2 = sum (zipWith (*) l1 l2)

isPrime :: Int -> Bool
isPrime x = not (any (\i -> x `mod` i == 0) [2 .. x - 1])

primes :: [Int]
primes = filter isPrime [2 ..]
