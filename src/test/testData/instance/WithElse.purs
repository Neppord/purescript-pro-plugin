module WithElse where

instance M a => A a a where
  always = 1
else instance M b => A a b where
  always = 2