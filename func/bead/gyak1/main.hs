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
    f c (x : xs) n
