module Tizenharom where

type Username = String

type Password = String

data Privilege = Unprivileged | Admin
  deriving (Eq, Show)

data Cookie = LoggedOut | LoggedIn Username Privilege
  deriving (Show)

type User = (Username, Password, Privilege)

db :: [User]
db =
  [ ("dumbledore", "abracadabra", Unprivileged),
    ("root", "secret", Admin),
    ("bela", "korte", Unprivileged)
  ]

users :: [User] -> [Username]
users db = [u | (u, _, _) <- db]

passwd :: Password -> Cookie -> [User] -> [User]
passwd _ _ [] = []
passwd pwd LoggedOut db = db
passwd pwd c@(LoggedIn username _) (user@(n, _, pr) : dbRest)
  | n == username = (n, pwd, pr) : dbRest
  | otherwise = user : passwd pwd c dbRest

delete :: Username -> Cookie -> [User] -> [User]
delete _ _ [] = []
delete user c@(LoggedIn _ Admin) (u@(n, _, _) : dbRest)
  | n == user = dbRest
  | otherwise = u : delete user c dbRest
delete _ _ db = db
