module Operator where
readJSON = runExcept <<< (readImpl <=< parseJSON)