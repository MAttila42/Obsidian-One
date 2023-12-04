{-# OPTIONS_GHC -Wno-unrecognised-pragmas #-}

{-# HLINT ignore "Use fst" #-}

module Tiz where

repeated :: Eq a => [a] -> [a]
repeated [] = []
repeated (x : xs)
  | x `elem` xs = filter (`elem` xs) (x : repeated xs)
  | otherwise = repeated xs

iterate' :: (a -> a) -> a -> [a]
iterate' f x = x : iterate' f (f x)

fibonacci :: Num a => [a]
fibonacci = map (\(x, _) -> x) $ iterate (\(x, y) -> (y, x + y)) (0, 1)
