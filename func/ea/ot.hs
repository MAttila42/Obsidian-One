module Ot where

import Prelude hiding (not)

not :: Bool -> Bool
not True = False
not _    = True

infixr 3 &:& -- (r = right; 3-as erősség az operációk végrehajtásának sorrendjében)
(&:&) :: Bool -> Bool -> Bool
(&:&) True x = x
(&:&) _    _ = False

infixl 7 `f`
f _ _ = True

--fst :: (a, b) -> a
--fst (True, _) = True
--fst (_, _) = error "First isn't True"
