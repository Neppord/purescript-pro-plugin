module Guarded where

x _ | f true || f false = 2
x y = y
