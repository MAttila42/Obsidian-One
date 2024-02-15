{-# OPTIONS_GHC -Wno-unrecognised-pragmas #-}

{-# HLINT ignore "Use all" #-}
{-# HLINT ignore "Use any" #-}
{-# HLINT ignore "Eta reduce" #-}

module Kilenc where

map' :: (a -> b) -> [a] -> [b]
map' _ [] = []
map' f (x : xs) = f x : map' f xs

filter' :: (a -> Bool) -> [a] -> [a]
filter' _ [] = []
filter' p (x : xs)
  | p x = x : filter' p xs
  | otherwise = filter' p xs

all' :: (a -> Bool) -> [a] -> Bool
all' _ [] = True
all' p (x : xs) = p x && all' p xs

all'' :: (a -> Bool) -> [a] -> Bool
all'' f l = and (map f l)

any' :: (a -> Bool) -> [a] -> Bool
any' _ [] = False
any' p (x : xs) = p x || all' p xs

any'' :: (a -> Bool) -> [a] -> Bool
any'' f l = or (map f l)

takeWhile' :: (a -> Bool) -> [a] -> [a]
takeWhile' _ [] = []
takeWhile' f (x : xs)
  | f x = x : takeWhile' f xs
  | otherwise = []

dropWhile' :: (a -> Bool) -> [a] -> [a]
dropWhile' _ [] = []
dropWhile' f lst@(x : xs)
  | f x = dropWhile' f xs
  | otherwise = lst

dropWord :: String -> String
dropWord str = dropWhile (/= ' ') str
