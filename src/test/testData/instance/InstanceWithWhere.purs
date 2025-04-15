module InstanceWithWhere where

instance readMaybe :: ReadForeign a => ReadForeign (Maybe a) where
  readImpl = readNullOrUndefined readImpl
    where
      readNullOrUndefined 1 = 1
      readNullOrUndefined x = x