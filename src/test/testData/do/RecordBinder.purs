module RecordBinder where

x = do
  {left, right} <- Maybe {left: 1, right: 2}
  Just left