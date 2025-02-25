-- 1. Melyek azok a gyümölcsök, amelyeket Micimackó szeret?
SELECT GYUMOLCS
  FROM SZERET
  WHERE nev = 'Micimackó';

-- 2. Melyek azok a gyümölcsök, amelyeket Micimackó nem szeret? (de valaki más igen)
SELECT DISTINCT GYUMOLCS
  FROM SZERET
  WHERE NEV != 'Micimackó'
MINUS
SELECT GYUMOLCSolcs
  FROM SZERET
  WHERE NEV = 'Micimackó';

-- 3. Kik szeretik az almát?
SELECT DISTINCT NEV
  FROM SZERET
  WHERE GYUMOLCS = 'alma';

-- 3+1. Kik nem szeretik a körtét? (de valami mást igen)
SELECT DISTINCT NEV
  FROM SZERET
  WHERE GYUMOLCS != 'korte';

-- 4. Kik azok, akik szeretik az almát, de nem szeretik a körtét?
SELECT DISTINCT NEV
  FROM SZERET
  WHERE GYUMOLCS = 'alma'
MINUS
SELECT NEV
  FROM SZERET
  WHERE GYUMOLCS = 'körte';

-- 5. Kik azok, akik az almát is szeretik és a körtét is?
SELECT DISTINCT NEV
  FROM SZERET
  WHERE GYUMOLCS = 'alma'
INTERSECT
SELECT NEV
  FROM SZERET
  WHERE GYUMOLCS = 'körte';
