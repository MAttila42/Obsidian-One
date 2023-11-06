module Gyak1 where

condAddToList :: (a, Bool) -> [a] -> [a]
condAddToList (x, b) l
  | b = x : l
  | otherwise = l

interval :: Int -> Int -> [Int]
interval a b = [a .. b]

headTail :: [a] -> (a, [a])
headTail (x : xs) = (x, xs)

howMany :: Char -> String -> Int
howMany c s = f c s 0
  where
    f c [] n = 0
    f c (x : xs) n
      | c == x = n + 1 + f c xs n
      | otherwise = n + f c xs n

letterize :: String -> [String]
letterize str = f str []
  where
    f :: String -> [String] -> [String]
    f [x] l = [x] : l
    f (x : xs) l = [x] : f xs l
