module Negy where

-- 1. feladat
fib :: Int -> Int
fib n = f 0 1 1 n
    where
        f :: Int -> Int -> Int -> Int -> Int
        f a b x n
            | x == n = b
            | otherwise = f b (a + b) (x + 1) n

-- 2. feladat
sum' :: [Int] -> Int
sum' m = f m 0
    where
        f :: [Int] -> Int -> Int
        f (s:xs) sum
            | xs == [] = sum + s
            | otherwise = f xs (sum + s)

-- 3. feladat
length' :: [Int] -> Int
length' m = f m 0
    where
        f :: [Int] -> Int -> Int
        f (s:xs) acc
            | xs == [] = acc + 1
            | otherwise = f xs (acc + 1)

av :: [Int] -> Double
av m = fromIntegral (sum' m) / fromIntegral (length' m)
