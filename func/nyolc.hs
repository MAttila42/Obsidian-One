{-# OPTIONS_GHC -Wno-unrecognised-pragmas #-}

{-# HLINT ignore "Use splitAt" #-}

module Nyolc where

breakOn :: Char -> String -> (String, String)
breakOn _ [] = ([], [])
breakOn ch str@(x : xs)
  | x == ch = ([], str)
  | otherwise = (x : a, b)
  where
    (a, b) = breakOn ch xs

-- Ez felejtős:
breakOn2 :: Char -> String -> (String, String)
breakOn2 _ [] = ([], [])
breakOn2 ch str =
  let i = f ch str 0
   in (take i str, drop i str)
  where
    f ch (x : xs) i
      | ch == x = i
      | otherwise = f ch xs (i + 1)

splitOn :: Char -> String -> [String]
splitOn _ [] = []
splitOn ch str
  | null b = [a]
  | otherwise = a : splitOn ch (tail b)
  where
    (a, b) = breakOn ch str

csv :: String -> [[String]]
csv str = [splitOn ',' line | line <- splitOn '\n' str]

take' :: (Ord a, Num a) => a -> [p] -> [p]
take' n (x : xs)
  | n <= 0 = []
  | otherwise = x : take' (n - 1) xs

drop' :: (Ord a, Num a) => a -> [p] -> [p]
drop' n l@(_ : xs)
  | n <= 0 = l
  | otherwise = drop' (n - 1) xs

langAndRegion :: String -> (String, String)
langAndRegion s = (take 2 s, drop 3 s)

zip' :: [p] -> [q] -> [(p, q)]
zip' (x : xs) (y : ys) = (x, y) : zip' xs ys
zip' _ _ = []

unzip' :: [(p, q)] -> ([p], [q])
unzip' [] = ([], [])
unzip' ((a, b) : l) = (a : as, b : bs)
  where
    (as, bs) = unzip' l
