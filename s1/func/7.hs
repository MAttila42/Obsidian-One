{-# OPTIONS_GHC -Wno-unrecognised-pragmas #-}

{-# HLINT ignore "Use foldr" #-}

module Het where

sum' :: Num a => [a] -> a
sum' [] = 0
sum' (x : xs) = x + sum' xs

last' :: [a] -> a
last' [] = error "Input list cannot be empty"
last' (x : xs)
  | null xs = x
  | otherwise = last' xs

and' :: [Bool] -> Bool
and' [] = True
and' (x : xs) = x && and' xs

or' :: [Bool] -> Bool
or' [] = False
or' (x : xs) = x || or' xs

repeat' :: Char -> [Char]
repeat' x = [x, x ..]

repeat'' :: a -> [a]
repeat'' x = [x | _ <- [0 ..]]

replicate' :: Int -> Char -> [Char]
replicate' n x = take n (repeat' x)

replicate'' :: (Eq t, Num t) => t -> a -> [a]
replicate'' n x = f n x []
  where
    f :: (Eq t, Num t) => t -> a -> [a] -> [a]
    f 0 x m = m
    f n x m = f (n - 1) x m ++ [x]

replicate''' :: Int -> Char -> [Char]
replicate''' n c
  | n > 0 = c : replicate'' (n - 1) c
  | otherwise = []

format :: Int -> [Char] -> [Char]
format w s = replicate' (w - length s) ' ' ++ s

insert :: Ord t => t -> [t] -> [t]
insert c [] = [c]
insert c (x : xs)
  | c < x = c : x : xs
  | otherwise = x : insert c xs

sort :: [Int] -> [Int]
sort [] = []
sort (n : ns) = insert n (sort ns)

merge :: Ord a => [a] -> [a] -> [a]
merge l1 [] = l1
merge [] l2 = l2
merge l1@(x : xs) l2@(y : ys)
  | x < y = x : merge xs l2
  | otherwise = y : merge l1 ys

mergeSort :: [Int] -> [Int]
mergeSort [] = []
mergeSort l@[_] = l
mergeSort l = merge (mergeSort l1) (mergeSort l2)
  where
    (l1, l2) = splitAt (length l `div` 2) l