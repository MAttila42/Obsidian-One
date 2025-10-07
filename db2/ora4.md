# B+ fa

## 1. Feladat

Van egy R táblánk, egy I1 sűrű és egy I2 ritkta indexünk az alábbi paraméterekkel: T(R) = 10000, bf(R) = 20, bf(I1) = 100, bf(I2) = 100. Számoljuk ki a következőket: B(R), B(I1), B(I2).

- B(R) = T(R)/bf(R) = 10000/20 = 500
- B(I1) = T(R)/bf(I1) = 10000/100 = 100
- B(I2) = B(R)/bf(I2) = 500/100 = 5

## Bitvektor 1. Feladat

DNEV   | FOGLALKOZAS | BELEPES | OAZON
-------|-------------|---------|------
SMITH  | CLERK       | 1980    | 20
ALLEN  | SALESMAN    | 1981    | 30
WARD   | CLERK       | 1981    | 30
JONES  | MANAGER     | 1983    | 20
MARTIN | SALESMAN    | 1981    | 30
BLAKE  | MANAGER     | 1983    | 30
CLARK  | MANAGER     | 1981    | 10
SCOTT  | ANALYST     | 1982    | 20
KING   | PRESIDENT   | 1981    | 10
TURNER | CLERK       | 1983    | 30

```sql
select dnev
  from dolgozo
 where belepes = 1981
   and foglalkozas = 'CLERK'
    or oazon = 20
   and foglalkozas = 'MANAGER';
```

## Bitvektor 2. Feladat

DNEV   | FOGLALKOZAS | BELEPES | OAZON
-------|-------------|---------|------
SMITH  | CLERK       | 1980    | 20
ALLEN  | SALESMAN    | 1981    | 30
WARD   | CLERK       | 1981    | 30
JONES  | MANAGER     | 1983    | 20
MARTIN | SALESMAN    | 1981    | 30
BLAKE  | MANAGER     | 1983    | 30
CLARK  | MANAGER     | 1981    | 10
SCOTT  | ANALYST     | 1982    | 20
KING   | PRESIDENT   | 1981    | 10
TURNER | CLERK       | 1983    | 30

Adjuk meg azoknak a dolgozóknak a nevét, akik nem 1981-ben
léptek be és a 10-es vagy 30-as osztályon dolgoznak.

```sql
select dnev
  from dolgozo
 where belepes <> 1981
   and (oazon = 10 or oazon = 30);
```

belepes<>1981 | oazon=10 | oazon=30 | eredmeny
--------------|----------|----------|----------
1             | 0        | 0        | 0
0             | 0        | 1        | 0
0             | 0        | 1        | 0
1             | 0        | 0        | 0
0             | 0        | 1        | 0
1             | 0        | 1        | 1
0             | 1        | 0        | 0
1             | 0        | 0        | 0
0             | 1        | 0        | 0
0             | 0        | 1        | 1

## Szakaszhossz kódolás Feladat

Tömörítsük a következő bitvektort szakaszhossz kódolással:

0000000000000000000000010000000101

---

i=23 -> 10111
j=5  -> 11110

1111010111

---

i=7 -> 111
j=3 -> 110

111110

---

i=1 -> 1
j=1 -> 0

10

---

=> 111101011111111010

## Szakaszhossz dekódolás Feladat

Fejtsük vissza a következő, szakaszhossz kódolással tömörített
bitvektort:

1111010101001011

---

11110|10101

i=21
j=5

-> 0000000000000000000001

---

0|0

i=0
j=1

-> 1

---

10|11

i=3
j=2

-> 0001

---

=> 000000000000000000000110001
