module Identity where

import Prelude
import Data.List
    ( toUnfodlable
    , fromFoldable
    )
import Data.List (
    toUnfodlable,
    fromFoldable)

a = 1

b1 =
    1

b2 =
    name

c1 = do 1

c2 = do
    1

d = do
    let
        x = 1
        y = 2
    x

e1 =
    let x = 1
    in x

e1 =
    let
        x = 1
    in x

e3 =
    let
        x = 1
    in
        x

e4 =
    let
        x = 1
        y = 1
    in
        x

f1 = case 1 of
    _ -> true

f2 = case 1 of
    _ ->
        true

f3 =
    case
        1,
        2
    of
        1, _ -> false
        _, _ -> true