module LargeForeignImport where

foreign import aVeryLongNameToImport :: forall parameter1. Unit -> Unit -> Unit -> (parameter1 -> parameter1 -> Unit) -> UndefinedOr parameter1 -> UndefinedOr parameter1 -> Unit
