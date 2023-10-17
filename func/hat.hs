module Hat where

import Data.Char (toUpper)

time :: [(Int, Int)]
time = [(h, m) | h <- [0 .. 23], m <- [0 .. 59]]

amtime :: [(Int, Int)]
amtime = [(h, m) | h <- [0 .. 23], h < 13, m <- [0 .. 59]]

main :: IO ()
main = do
  let a = (length time == 1440) && (length amtime == 780)
  if a
    then print "ok"
    else print "not ok"

isPrime :: Integer -> Bool
isPrime x = (x >= 2) && null ([d | d <- [2 .. (x - 1)], x `mod` d == 0])

primes :: [Integer]
primes = [d | d <- [2 ..], isPrime d]

allPositives :: [Int] -> Bool
allPositives l = null [d | d <- l, d <= 0]

dominoes :: [(Int, Int)]
dominoes = [(a, b) | a <- [0 .. 6], b <- [a .. 6]]

pairs :: [(Integer, Integer)]
pairs = [(a, n - a) | n <- [0 ..], a <- [0 .. n]]

alphabet :: [(Int, Char)]
alphabet = zip [0 ..] ['a' .. 'z']

range :: Int -> Int -> [Int]
range a b =
  if a <= b
    then [a .. b]
    else [a, a - 1 .. b]

minimum' :: [Int] -> Int
minimum' (x : xs) = f xs x
  where
    f :: [Int] -> Int -> Int
    f (x : xs) min
      | null xs && x < min = x
      | null xs && x > min = min
      | x < min = f xs x
      | x > min = f xs min
