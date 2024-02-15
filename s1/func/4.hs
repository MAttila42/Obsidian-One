{-# OPTIONS_GHC -Wno-unrecognised-pragmas #-}

{-# HLINT ignore "Eta reduce" #-}
{-# HLINT ignore "Use foldr" #-}
{-# HLINT ignore "Use foldl" #-}

module Negy where

add1 a b = a + b

add2 a b = (+) a b

add3 a = (+) a

add4 = (+)

f (a, b) (c, d) = (a * b, c * d)

add' :: Int -> Int -> (Int, Int)
add' 0 0 = (0, 0)
add' 1 0 = (1, 0)
add' 0 1 = (1, 0)
add' 1 1 = (0, 1)

paren :: Char -> Char -> Bool
paren '(' ')' = True
paren '[' ']' = True
paren '{' '}' = True

calc :: (Int, Char, Int) -> Int
calc (a, '+', b) = a + b
calc (a, '-', b) = a - b
calc (a, '*', b) = a * b
calc (a, '/', b) = div a b

length' :: [Int] -> Int
length' [] = 0
length' (x : xs) = 1 + length' xs

length2 :: Num a => [p] -> a
length2 a = f a 0
  where
    f [] n = n
    f (_ : xs) n = f xs (n + 1)
