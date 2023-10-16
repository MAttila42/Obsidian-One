module Ot where

listgen :: Int -> [Int]
listgen n = [1 .. n]

listDiff :: Eq a => [a] -> [a] -> [a]
listDiff x y = f x y []
  where
    f :: Eq a => [a] -> [a] -> [a] -> [a]
    f (x:xs) y m
      | xs == []   = if x `elem` y then m else m ++ [x]
      | x `elem` y = f xs y m
      | otherwise  = f xs y (m ++ [x])

positive :: (Num a, Ord a) => [a] -> a
positive x = f x 1
  where
    f :: (Num a, Ord a) => [a] -> a -> a
    f (x:xs) m
      | xs == []  = if x > 0 then m * x else m
      | x > 0     = f xs (m * x)
      | otherwise = f xs m
