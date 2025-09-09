select *
  from dolgozo;

-- 1. Kik azok a dolgozók, akik 1982.01.01 után léptek be a céghez?
select dnev
  from dolgozo
 where belepes > to_date('1982.01.01','YYYY.MM.DD');

-- 2. Adjuk meg azon dolgozók nevét, akik nevének a második betűje 'A'.
select dnev
  from dolgozo
 where substr(
   lower(dnev),
   2,
   1
) = 'a';

select dnev
  from dolgozo
 where lower(dnev) like '_a%';

-- 3. Adjuk meg azon dolgozók nevét, akik nevében van legalább két 'L' betű.
select dnev
  from dolgozo
 where instr(
   dnev,
   'L',
   1,
   2
) > 0;

select dnev
  from dolgozo
 where lower(dnev) like '%l%l%';

-- 4. Listázzuk ki a dolgozók nevét és fizetését, valamint jelenítsük meg a fizetésüket grafikusan is úgy, hogy a fizetést 1000-re kerekítve, minden 1000-t egy '#' jelöl.
select dnev,
       fizetes,
       lpad(
          ' ',
          trunc(
             fizetes,
             -3
          ) / 1000 + 1,
          '#'
       ) as grafikon
  from dolgozo
 order by fizetes desc;

-- 5. Adjuk meg, hogy milyen napra esett KING belépési dátuma hónapjának utolsó napja.
select to_char(
   last_day(belepes),
   'Day'
) as nap
  from dolgozo
 where dnev = 'KING';

-- 6. Adjuk meg azokat a név-főnök párokat, ahol a két ember neve ugyan annyi betűből áll.
select b.dnev as beosztott,
       f.dnev as fonok
  from dolgozo b,
       dolgozo f
 where b.fonoke = f.dkod
   and length(b.dnev) = length(f.dnev);


create table fiz_kategoria
   as
      select *
        from kotroczo.fiz_kategoria;

select *
  from fiz_kategoria;

select *
  from dolgozo,
       fiz_kategoria
 where fizetes between also and felso;

select *
  from dolgozo
  join fiz_kategoria
on fizetes between also and felso;