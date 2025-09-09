select *
  from dolgozo;
select *
  from osztaly;
select *
  from fiz_kategoria;

-- 1. Adjuk meg azoknak a dolgozóknak a neveit, akik a kettes fizetési kategóriába tartoznak.
select dnev
  from dolgozo d
  join fiz_kategoria f
on d.fizetes between f.also and f.felso
 where f.kategoria = 2;

-- 2. Adjuk meg azokra az osztályokra az átlag fizetést, ahol az nagyobb, mint 2000.
select oazon,
       avg(fizetes) atlag_fizetes
  from dolgozo
 group by oazon
having avg(fizetes) > 2000;

-- 3. Adjuk meg az átlagfizetést, azokon az osztályokon, ahol legalább 4-en dolgoznak.
select oazon,
       avg(fizetes)
  from dolgozo
 group by oazon
having count(*) >= 4;

-- 4. Adjuk meg az átlagfizetéseket és telephelyeket, azokon az osztályokon, ahol legalább 4-en dolgoznak.
select oazon,
       o.telephely,
       avg(d.fizetes)
  from dolgozo d
natural join osztaly o
 group by oazon,
          o.telephely
having count(*) >= 4;

-- 5. Adjuk meg azon osztályok nevét és telephelyét, ahol az átlag fizetés nagyobb, mint 2000.
select o.onev,
       o.telephely
  from dolgozo d
natural join osztaly o
 group by o.onev,
          o.telephely
having avg(d.fizetes) > 2000;

-- 6. Adjuk meg azokat a fizetési kategóriákat, amelyekbe pontosan 3 dolgozó fizetése esik.
select fk.kategoria
  from fiz_kategoria fk
  join dolgozo d
on d.fizetes between fk.also and fk.felso
 group by fk.kategoria
having count(*) = 3;

-- 7. Adjuk meg azon osztályok és telephelyek nevét, amelyeken van 1-es fizetési kategóriájú dolgozó.
select o.onev,
       o.telephely
  from dolgozo d
natural join osztaly o
  join fiz_kategoria fk
on d.fizetes between fk.also and fk.felso
 where fk.kategoria = 1
 group by o.onev,
          o.telephely;

-- 8. Kik szeretnek minden gyümölcsöt?
select nev
  from szeret
 group by nev
having count(*) = (
   select count(distinct gyumolcs)
     from szeret
);