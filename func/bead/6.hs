module Hat where

anyToList :: (a, a, a) -> [a]
anyToList (x, y, z) = [x, y, z]

double' :: [a] -> [a]
double' l = f l []
  where
    f :: [a] -> [a] -> [a]
    f [] m = m
    f (x : xs) m = f xs (m ++ [x, x])

filter' :: (Eq a) => [a] -> [a]
filter' l = f l []
  where
    f :: (Eq a) => [a] -> [a] -> [a]
    f [] [] = []
    f (x : xs) [] = f xs [x]
    f [] m = m
    f (x : xs) m
      | x == last m = f xs m
      | otherwise = f xs (m ++ [x])

ordered :: (Ord a) => [a] -> Bool
ordered (x1 : x2 : xs)
  | null xs = x1 <= x2
  | otherwise = x1 <= x2 && ordered (x2 : xs)

min' :: (Ord a) => [a] -> a
min' [] = error "The input list cannot be empty"
min' (x : xs)
  | null xs = x
  | otherwise = f (x : xs) x
  where
    f :: (Ord a) => [a] -> a -> a
    f [] t = t
    f (x : xs) t
      | x < t = f xs x
      | otherwise = f xs t
