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

type Health = Int

type Spell = (Integer -> Integer)

type Army = [Unit]

type EnemyArmy = Army

type Amount = Integer

data State a = Alive a | Dead
  deriving (Eq)

instance (Show a) => Show (State a) where
  show :: (Show a) => State a -> String
  show (Alive a) = show a
  show Dead = "Dead"

data Entity = Golem Health | HaskellElemental Health
  deriving (Eq, Show)

data Mage = Master Name Health Spell

instance Show Mage where
  show :: Mage -> String
  show (Master n h _)
    | h < 5 = "Wounded " ++ n
    | otherwise = n

instance Eq Mage where
  (==) :: Mage -> Mage -> Bool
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
  show :: Unit -> String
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

-- fight :: EnemyArmy -> Army -> Army
-- fight ((M (S s)) : es) (a : (x : xs)) = s `useSpell`
-- fight (e : es) (a : as) = (e `damage` a) : fight es as
--   where
--     damage :: Unit -> Unit -> Unit
--     damage e a =
