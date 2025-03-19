create table dolgozo2
   as
      select *
        from kotroczo.dolgozo;

create table osztaly2
   as
      select *
        from kotroczo.osztaly;

select *
  from dolgozo2;
select *
  from osztaly2;
select *
  from fiz_kategoria;

-- 1. Töröljük azokat a dolgozókat, akiknek a jutaléka NULL.
delete from dolgozo2
 where jutalek is null;

-- 2. Töröljük azokat a dolgozókat, akiknek a belépési dátuma 1982 előtti.
delete from dolgozo2
 where belepes < to_date('1982.01.01','YYYY.MM.DD');

-- 3. Töröljük azokat a dolgozókat, akiknek a telephelye DALLAS.
delete from dolgozo2
 where dkod in (
   select dkod
     from dolgozo2
   natural join osztaly2
    where telephely = 'DALLAS'
);

-- 4. Töröljük azokat a dolgozókat, akiknek a fizetése kisebb, mint az átlag fizetés.
delete from dolgozo2
 where fizetes < (
   select avg(fizetes)
     from dolgozo2
);

-- 5. Töröljük ki azon osztályokat, amelyeknek 2 olyan dolgozója van, akik a 2-es fizetési kategóriába esnek.
delete from osztaly2
 where oazon in (
   select oazon
     from dolgozo2
     join fiz_kategoria
   on fizetes between also and felso
    where kategoria = 2
    group by oazon
   having count(*) = 2
);

-- 6. Vigyünk fel egy 'Kovacs' nevű dolgozót a 10-es osztályra a következő értékekkel:
-- dkod = 1
-- dnev = 'Kovacs'
-- oazon = 10
-- belepes = aktuális dátum
-- fizetes = a 10-es osztály átlagfizetése
insert into dolgozo2 (
   dkod,
   dnev,
   oazon,
   belepes,
   fizetes
) values ( 1,
           'Kovacs',
           10,
           sysdate,
           (
              select avg(fizetes)
                from dolgozo2
               where oazon = 10
           ) );
commit;

-- 7. Növeljük meg a 20-as osztályon dolgozók fizetését 20%-kal.
update dolgozo2
   set
   fizetes = fizetes * 1.2
 where oazon = 20;
commit;

-- 8. Növeljük meg azon dolgozók fizetését 500-zal, akiknek a jutaléka NULL vagy kisebb a fizetése az átlagnál.
update dolgozo2
   set
   fizetes = fizetes + 500
 where jutalek is null
    or fizetes < (
   select avg(fizetes)
     from dolgozo2
);
commit;


rollback;