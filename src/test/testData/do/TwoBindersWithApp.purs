module TwoBindersWithApp where

x = do
    { head: x } <- Just arr
    { head: y } <- Just x
    y