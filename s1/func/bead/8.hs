{-# OPTIONS_GHC -Wno-unrecognised-pragmas #-}

{-# HLINT ignore "Use foldr" #-}

module Nyolc where

splitAt' :: Int -> [a] -> ([a], [a])
splitAt' _ [] = ([], [])
splitAt' n l@(x : xs)
  | n > 0 = (x : l1, l2)
  | otherwise = ([], l)
  where
    (l1, l2) = splitAt' (n - 1) xs

nub' :: (Eq a) => [a] -> [a]
nub' [] = []
nub' (x : xs) = x : nub' (f x xs)
  where
    f :: (Eq a) => a -> [a] -> [a]
    f _ [] = []
    f x (y : ys)
      | x == y = f x ys
      | otherwise = y : f x ys

concat' :: [[a]] -> [a]
concat' [] = []
concat' (x : xs) = x ++ concat' xs
