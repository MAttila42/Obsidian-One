{-# OPTIONS_GHC -Wno-unrecognised-pragmas #-}

{-# HLINT ignore "Use elem" #-}

module Kilenc where

elem' :: (Eq a) => a -> [a] -> Bool
elem' x = any (== x)

hasAny :: (Eq a) => [a] -> [a] -> Bool
hasAny l1 l2 = any (`elem` l2) l1

users :: [(String, String)]
users = [ ("mrbean", "4321"), ("admin", "s3cr3t"), ("finn", "algebraic")]

doesUserExist :: String -> [(String, String)] -> Bool
doesUserExist name = any (\(n, _) -> n == name)
