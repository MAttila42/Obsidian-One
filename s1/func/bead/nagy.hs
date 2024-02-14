{-# OPTIONS_GHC -Wno-unrecognised-pragmas #-}

{-# HLINT ignore "Eta reduce" #-}

module Nagy where

showState :: (Show a) => a -> String
showState a = show a

showMage :: (Show a) => a -> String
showMage a = show a

eqMage :: (Eq a) => a -> a -> Bool
eqMage a b = a == b

showUnit :: (Show a) => a -> String
showUnit a = show a

showOneVOne :: (Show a) => a -> String
showOneVOne a = show a

type Name = String

type Health = Integer

type Spell = (Integer -> Integer)

type Army = [Unit]

type EnemyArmy = Army

type Amount = Integer

data State a = Alive a | Dead
  deriving (Eq)

instance (Show a) => Show (State a) where
  show (Alive a) = show a
  show Dead = "Dead"

data Entity = Golem Health | HaskellElemental Health
  deriving (Eq, Show)

data Mage = Master Name Health Spell

instance Show Mage where
  show (Master n h _)
    | h < 5 = "Wounded " ++ n
    | otherwise = n

instance Eq Mage where
  Master n1 h1 _ == Master n2 h2 _ = n1 == n2 && h1 == h2

papi :: Mage
papi =
  let tunderpor enemyHP
        | enemyHP < 8 = 0
        | even enemyHP = div (enemyHP * 3) 4
        | otherwise = enemyHP - 3
   in Master "Papi" 126 tunderpor

java :: Mage
java = Master "Java" 100 (\x -> x - mod x 9)

traktor :: Mage
traktor = Master "Traktor" 20 (\x -> div (x + 10) (mod x 4 + 1))

jani :: Mage
jani = Master "Jani" 100 (\x -> x - div x 4)

skver :: Mage
skver = Master "Skver" 100 (\x -> div (x + 4) 2)

data Unit = M (State Mage) | E (State Entity)
  deriving (Eq)

instance Show Unit where
  show (M (Alive m)) = show m
  show (E (Alive e)) = show e
  show _ = "Dead"

isAlive :: Unit -> Bool
isAlive (M (Alive _)) = True
isAlive (E (Alive _)) = True
isAlive _ = False

formationFix :: Army -> Army
formationFix [] = []
formationFix a = filter isAlive a ++ filter (not . isAlive) a

over :: Army -> Bool
over a = not (any isAlive a)

potionMaster :: Mage
potionMaster =
  let plx x
        | x > 85 = x - plx (div x 2)
        | x == 60 = 31
        | x >= 51 = 1 + mod x 30
        | otherwise = x - 7
   in Master "PotionMaster" 170 plx

fight :: EnemyArmy -> Army -> Army
fight (e@(M _) : es) (a : as) = (e `damage` a) : fight es (map (\x -> e `damage` x) as)
fight (e : es) (a : as) = (e `damage` a) : fight es as
fight _ a = a

damage :: Unit -> Unit -> Unit
damage (E (Alive (Golem _))) a = a `modifyHealthBy` (\h -> h - 1)
damage (E (Alive (HaskellElemental _))) a = a `modifyHealthBy` (\h -> h - 3)
damage (M (Alive (Master _ _ s))) a = a `modifyHealthBy` s
damage (E Dead) a = a
damage (M Dead) a = a

modifyHealthBy :: Unit -> (Integer -> Integer) -> Unit
modifyHealthBy (E (Alive (Golem h))) f
  | f h < 1 = E Dead
  | otherwise = E (Alive (Golem (f h)))
modifyHealthBy (E (Alive (HaskellElemental h))) f
  | f h < 1 = E Dead
  | otherwise = E (Alive (HaskellElemental (f h)))
modifyHealthBy (M (Alive (Master n h s))) f
  | f h < 1 = M Dead
  | otherwise = M (Alive (Master n (f h) s))
modifyHealthBy a@(E Dead) modify = a
modifyHealthBy a@(M Dead) modify = a

haskellBlast :: Army -> Army
haskellBlast [] = []
haskellBlast a
  | count a <= 5 = map (\x -> x `modifyHealthBy` (\h -> h - 5)) a
  | otherwise = take i a ++ haskellBlast (take 5 (drop i a)) ++ drop (i + 5) a
  where
    n = fromIntegral (bestPossibleScore a 0)
    i = fromIntegral (bestSpot a (toInteger n) 0)

count :: Army -> Integer
count a = sum (map (const 1) a)

bestSpot :: Army -> Integer -> Integer -> Integer
bestSpot (a : xs@(b : c : d : e : _)) n i
  | possibleScore army == n = i
  | otherwise = bestSpot xs n (i + 1)
  where
    army = [a, b, c, d, e]

bestPossibleScore :: Army -> Integer -> Integer
bestPossibleScore army@[a, b, c, d, e] n
  | possibleScore army > n = possibleScore army
  | otherwise = n
bestPossibleScore (a : xs@(b : c : d : e : _)) n
  | possibleScore army > n = bestPossibleScore xs (possibleScore army)
  | otherwise = bestPossibleScore xs n
  where
    army = [a, b, c, d, e]

possibleScore :: Army -> Integer
possibleScore a = sum (map score a)

score :: Unit -> Integer
score (M (Alive (Master _ h _)))
  | h > 5 = 5
  | otherwise = h
score (E (Alive (Golem h)))
  | h > 5 = 5
  | otherwise = h
score (E (Alive (HaskellElemental h)))
  | h > 5 = 5
  | otherwise = h
score (M Dead) = 0
score (E Dead) = 0

multiHeal :: Health -> Army -> Army
multiHeal _ [] = []
multiHeal h a
  | countAliveTill a h 0 == 0 = a
  | h > 0 = multiHeal (h - countAliveTill a h 0) (heal h a)
  | otherwise = a

heal :: Health -> Army -> Army
heal h [] = []
heal h army@(a : as)
  | h == 0 = army
  | isAlive a = a `modifyHealthBy` (+ 1) : heal (h - 1) as
  | otherwise = a : heal h as

countAliveTill :: Army -> Integer -> Integer -> Integer
countAliveTill [] _ n = n
countAliveTill (a : as) k n
  | n >= k = n
  | isAlive a = countAliveTill as k (n + 1)
  | otherwise = countAliveTill as k n
