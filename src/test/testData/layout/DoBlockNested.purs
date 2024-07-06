module DoBlockNested where

x = do
  let
    y = do
      42
  y