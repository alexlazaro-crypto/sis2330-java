module Main where

import Lib (suma)

main :: IO ()
main = do
  putStrLn "Ingresa el primer numero"
  l1 <- getLine
  putStrLn "Ingresa el segundo numero"
  l2 <- getLine
  let n1 = read l1 :: Int
  let n2 = read l2 :: Int
  let r = suma n1 n2
  putStrLn ("La suma es " ++ show r)
