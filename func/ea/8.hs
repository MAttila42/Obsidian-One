module Nyolc where

map' :: (t -> a) -> [t] -> [a]
map' f ls = [f x | x <- ls]

filter' :: (a -> Bool) -> [a] -> [a]
filter' p [] = []
filter' p (x : xs)
  | p x = x : filter' p xs
  | otherwise = filter' p xs

takeWhile' :: (a -> Bool) -> [a] -> [a]
takeWhile' p [] = []
takeWhile' p (x : xs)
  | p x = x : takeWhile' p xs
  | otherwise = []

span' :: (a -> Bool) -> [a] -> ([a], [a])
span' p [] = ([], [])
span' p l@(x : xs)
  | p x = (x : l1, l2)
  | otherwise = ([], l)
  where
    (l1, l2) = span' p xs
