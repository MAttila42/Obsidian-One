module Hat where

swap :: (a, b) -> (b, a)
swap (x, y) = (y, x)

-- A (:) egy jobb-asszociatív operátor:
-- 1:2:3:[] == 1:(2:(3:[]))

-- [1, 2, 3]
-- 1 : [2, 3]
-- x : xs
-- f (x : xs) = (x, xs)

err = error "Így kell hibaüzenetet kiírni"
