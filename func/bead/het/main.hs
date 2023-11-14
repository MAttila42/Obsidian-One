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
orderedData (x@(_, t, _, _) : xs)
  | t < mt = x : orderedData xs
  | otherwise = orderedData (xs ++ [x])
  where
    ((_, mt, _, _) : _) = minMax xs
