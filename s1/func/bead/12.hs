module Tizenketto where

data ExprType = Add Int Int | Sub Int Int | Mul Int Int | Div Int Int

safeEval :: ExprType -> Maybe Int
safeEval (Div _ 0) = Nothing
safeEval (Add a b) = Just (a + b)
safeEval (Sub a b) = Just (a - b)
safeEval (Mul a b) = Just (a * b)
safeEval (Div a b) = Just (a `div` b)

data MathResult = DivByZero String | Result Int
  deriving (Show, Eq)

safeEval' :: ExprType -> MathResult
safeEval' (Div _ 0) = DivByZero "Div by zero error"
safeEval' (Add a b) = Result (a + b)
safeEval' (Sub a b) = Result (a - b)
safeEval' (Mul a b) = Result (a * b)
safeEval' (Div a b) = Result (a `div` b)
