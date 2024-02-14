module LastHomework where

import Data.Char
import Data.List

which :: ([Char], [Char], [Char]) -> Char -> Int
which (a, b, c) ch
  | ch `isIn` a = 1
  | ch `isIn` b = 2
  | ch `isIn` c = 3
  | otherwise = 0

isIn :: Char -> [Char] -> Bool
isIn _ [] = False
isIn ch (x : xs)
  | x == ch = True
  | otherwise = isIn ch xs

matches :: (Int, Int) -> (Int, Int) -> Bool
matches (_, a) (b, _) = a == b

toUpperCase :: String -> String
toUpperCase [] = []
toUpperCase (x : xs) = toUpper x : xs

swap :: Maybe a -> b -> Maybe b
swap Nothing _ = Nothing
swap (Just _) b = Just b

numeric :: String -> Int
numeric = foldr ((+) . value) 0
  where
    value :: Char -> Int
    value ch
      | ch == 'x' = 1
      | ch == 'w' = 2
      | ch == 'r' = 4

pythagoreans :: [(Int, Int, Int)]
pythagoreans = [(a, b, c) | a <- [1 .. 100], b <- [a .. 100], c <- [b .. 100], a ^ 2 + b ^ 2 == c ^ 2]

hasLongWord :: Int -> String -> Bool
hasLongWord n str = any (\w -> length w >= n) (words str)

align :: Int -> String -> String
align n str = replicate (n - length str) ' ' ++ str

modify :: (a -> Maybe a) -> [a] -> [a]
modify _ [] = []
modify f (x : xs)
  | isNothing (f x) = xs
  | otherwise = result : xs
  where
    isNothing :: Maybe a -> Bool
    isNothing Nothing = True
    isNothing _ = False
    (Just result) = f x

isLonger :: [a] -> Int -> Bool
isLonger [] _ = False
isLonger (x : xs) n
  | n == 0 = True
  | otherwise = isLonger xs (n - 1)

accentPairs = [('á', 'a'), ('é', 'e'), ('í', 'i'), ('ó', 'o'), ('ö', 'o'), ('ő', 'o'), ('ú', 'u'), ('ü', 'u'), ('ű', 'u')]

removeAccents :: String -> String
removeAccents [] = []
removeAccents (x : xs)
  | x `isIn` a = removeAccent x accentPairs : removeAccents xs
  | otherwise = x : removeAccents xs
  where
    (a, b) = unzip accentPairs
    removeAccent :: Char -> [(Char, Char)] -> Char
    removeAccent ch ((a, b) : xs)
      | ch == a = b
      | otherwise = removeAccent ch xs

strip :: String -> String
strip str = reverse (dropWhile (== '_') (reverse (dropWhile (== '_') str)))

data RPS = Rock | Paper | Scissors
  deriving (Eq)

beats :: RPS -> RPS
beats Rock = Scissors
beats Paper = Rock
beats Scissors = Paper

firstBeats :: [RPS] -> [RPS] -> Int
firstBeats (x : xs) (y : ys)
  | beats x == y = 1 + firstBeats xs ys
  | otherwise = firstBeats xs ys
firstBeats _ _ = 0

data Temperature = Daytime Int | Night Int

isDaytime :: Temperature -> Bool
isDaytime (Daytime _) = True
isDaytime _ = False

extremes :: [Temperature] -> (Int, Int)
extremes l = (maxIn $ dayValues l, minIn $ nightValues l)

dayValues :: [Temperature] -> [Int]
dayValues [] = []
dayValues (Daytime x : xs) = x : dayValues xs
dayValues (_ : xs) = dayValues xs

nightValues :: [Temperature] -> [Int]
nightValues [] = []
nightValues (Night x : xs) = x : nightValues xs
nightValues (_ : xs) = nightValues xs

maxIn :: [Int] -> Int
maxIn [x] = x
maxIn (x : xs) = max x $ maxIn xs

minIn :: [Int] -> Int
minIn [x] = x
minIn (x : xs) = min x $ minIn xs
