{-# OPTIONS_GHC -Wno-unrecognised-pragmas #-}
{-# HLINT ignore "Redundant if" #-}
{-# HLINT ignore "Use otherwise" #-}

module Harom where

f :: Integer -> Bool
f = (>5)

inR :: Ord a => a -> a -> a -> Bool
inR min max x = x >= min && x <= max

inRr min max x =
  let
    ilb = min <= x
    iub = max >= x
  in ilb && iub

inR2 min max x = ilb && iub
  where
    ilb = min <= x
    iub = max >= x

-- Ilyet nem illik, ha a felső is megoldható
inR3 min max x =
  if ilb then
    iub
  else
    False
  where
    ilb = min <= x
    iub = max >= x

fac :: (Ord t, Num t) => t -> t
fac n =
  if n <= 1 then
    1
  else
    n * fac (n - 1)

fac2 n
  | n <= 1 = 1
  | otherwise = n * fac2 (n - 1)

-- Ilyet nem illik, a felső megoldás jobb
fac3 n
  | n <= 1 = 1
  | True = n * fac3 (n - 1)

-- Ez már egy végrekurzív függvény
recf :: (Ord t, Num t) => t -> t -> t
recf n acc
  | n <= 1 = acc
  | otherwise = recf (n - 1) (n * acc) -- Mert itt nem végzünk vele műveletet,
  -- nem kell eltárolnia a haskellnek az előző értéket, a recf függvény újbóli
  -- meghívásával már kidobható a memóroából a hívó függvény, hisz már nincs több
  -- dolga

-- Ugyan az, mint az előbbi, csak itt nem kell acc paramétert is megadni
factr :: (Ord t, Num t) => t -> t
factr n = f n 1
  where
    f n acc
      | n <= 1 = acc
      | otherwise = f (n - 1) (n * acc)
