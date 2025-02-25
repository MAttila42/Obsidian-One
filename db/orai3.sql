create table dolgozo
   as
      select *
        from kotroczo.dolgozo;
drop table osztaly;
create table osztaly
   as
      select *
        from kotroczo.osztaly;

select *
  from dolgozo;
select *
  from osztaly;

-- 1. kik azok a dolgozók, akik a 10-es vagy a 20-as osztályon dolgoznak?
select dnev
  from dolgozo
 where oazon = 10
    or oazon = 20; -- in (10, 20)

-- 2. Kik azok a dolgozók, akiknek a jutaléka nem nagyobb, mint 600?
select dnev
  from dolgozo
 where jutalek <= 600
    or jutalek is null;

-- 3. Adjuk meg azoknak a dolgozóknak a nevét és a fizetésük kétszeresét,
-- akik a 10-es oszályon dolgoznak.
select dnev,
       fizetes * 2 fiz2
  from dolgozo
 where oazon = 10;


select *
  from szeret;
select *
  from szeret sz1,
       szeret sz2;

-- 4. Kik azok, akik legalább két féle gyümölcsöt szeretnek?
select distinct sz1.nev
  from szeret sz1,
       szeret sz2
 where sz1.nev = sz2.nev
   and sz1.gyumolcs != sz2.gyumolcs;

-- 5. Kik azok, akik legalább három féle gyümölcsöt szeretnek?
select distinct sz1.nev
  from szeret sz1,
       szeret sz2,
       szeret sz3
 where sz1.nev = sz2.nev
   and sz2.nev = sz3.nev
   and sz1.gyumolcs != sz2.gyumolcs
   and sz2.gyumolcs != sz3.gyumolcs
   and sz1.gyumolcs != sz3.gyumolcs;

-- 6. Kik szeretnek legfeljebb két féle gyömölcsöt?
select distinct nev
  from szeret
minus
select sz1.nev
  from szeret sz1,
       szeret sz2,
       szeret sz3
 where sz1.nev = sz2.nev
   and sz2.nev = sz3.nev
   and sz1.gyumolcs != sz2.gyumolcs
   and sz2.gyumolcs != sz3.gyumolcs
   and sz1.gyumolcs != sz3.gyumolcs;

-- 7. Kik azok a dolgozók, akiknek a főnöke a KING?
select d1.dnev
  from dolgozo d1,
       dolgozo d2
 where d1.fonoke = d2.dkod
   and d2.dnev = 'KING';

select dnev
  from dolgozo
 where fonoke in (
   select dkod
     from dolgozo
    where dnev = 'KING'
);

-- 8. Kik azok a dolgozók, akik többet keresnek a főnöküknél?
select d.dnev
  from dolgozo d,
       dolgozo f
 where d.fonoke = f.dkod
   and d.fizetes > f.fizetes;

-- 9. Kik azok a dolgozók, akik főnökének a főnöke a KING?
select distinct d.dnev
  from dolgozo d,
       dolgozo f,
       dolgozo ff
 where d.fonoke = f.dkod
   and f.fonoke = ff.dkod
   and ff.dnev = 'KING';


select *
  from dolgozo
natural join osztaly;

-- 10. Kik azok a dolgozók, akiknek a telephelye a DALLAS vagy CHICAGO?
select distinct dnev
  from dolgozo
natural join osztaly
 where osztaly.telephely = 'DALLAS'
    or osztaly.telephely = 'CHICAGO';
