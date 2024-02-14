module Het where

getData :: [(Int, Int, Int, Int)] -> [(Int, Int, Int, Int)]
getData [] = []
getData (x : xs)
  | x `elem` xs = getData xs
  | otherwise = x : getData xs

minMax :: [(Int, Int, Int, Int)] -> [(Int, Int, Int, Int)]
minMax [] = []
minMax (x : xs) = min xs x ++ max xs x
  where
    min :: [(Int, Int, Int, Int)] -> (Int, Int, Int, Int) -> [(Int, Int, Int, Int)]
    min [] m = [m]
    min (x@(_, t, _, _) : xs) m@(_, mt, _, _)
      | t < mt = min xs x
      | otherwise = min xs m

    max :: [(Int, Int, Int, Int)] -> (Int, Int, Int, Int) -> [(Int, Int, Int, Int)]
    max [] m = [m]
    max (x@(_, t, _, _) : xs) m@(_, mt, _, _)
      | t > mt = max xs x
      | otherwise = max xs m

getDataByTime :: (Int, Int) -> (Int, Int) -> [(Int, Int, Int, Int)] -> [(Int, Int, Int, Int)]
getDataByTime (h1, m1) (h2, m2) l = [x | x@(_, _, h, m) <- l, f h m >= t1 && f h m <= t2]
  where
    f h m = h * 60 + m
    t1 = f h1 m1
    t2 = f h2 m2

orderedData :: [(Int, Int, Int, Int)] -> [(Int, Int, Int, Int)]
orderedData [] = []
orderedData [x] = [x]
orderedData (x@(_, t, _, _) : xs)
  | t < mt = x : orderedData xs
  | otherwise = orderedData (xs ++ [x])
  where
    ((_, mt, _, _) : _) = minMax xs

orderedBy :: Int -> [(Int, Int, Int, Int)] -> [(Int, Int, Int, Int)]
orderedBy _ [] = []
orderedBy n (x@(p, t, h, m) : xs) = insert n x (orderedBy n xs)
  where
    insert :: Int -> (Int, Int, Int, Int) -> [(Int, Int, Int, Int)] -> [(Int, Int, Int, Int)]
    insert n x [] = [x]
    insert n x@(p1, t1, h1, m1) v@(head@(p2, t2, h2, m2) : tail)
      | n == 1 && p1 < p2 = x : v
      | n == 2 && t1 < t2 = x : v
      | n == 3 && h1 < h2 = x : v
      | n == 4 && m1 < m2 = x : v
      | otherwise = head : insert n x tail
