accept nev char prompt 'Írd be a neved: ';
begin
   dbms_output.put_line('Név: &nev');
end;
/

-- Írjunk egy PLSQL nem tárolt eljárást, amely bekéri egy dolgozó nevét a felhasználótól, aztán pedig kiírja ennek a dolgozónak a fizetését.
accept nev char prompt 'Add meg a dolgozó nevét: ';
declare
   fiz dolgozo.fizetes%type;
begin
   select fizetes
     into fiz
     from dolgozo
    where dnev = upper('&nev');
   dbms_output.put_line('&nev fizetése: ' || fiz);
exception
   when no_data_found then
      dbms_output.put_line('Nincs ilyen dolgozó!');
   when others then
      dbms_output.put_line('Ismeretlen hiba!');

   -- no_data_found
   -- cursor_already_open
   -- invalid_cursor
   -- rowtype_mismatch
   -- too_many_rows
   -- zero_divide
end;
/

accept kor number prompt 'Add meg az életkorod: ';
declare
   rossz_ertek exception;
begin
   if '&kor' < 0
   or '&kor' > 100 then
      raise rossz_ertek;
   end if;
   dbms_output.put_line('Életkorod: &kor');
exception
   when rossz_ertek then
      dbms_output.put_line('Hibás életkort adtál meg!');
end;
/

drop table dolgozo2;
create table dolgozo2
   as
      select *
        from dolgozo;
select *
  from dolgozo2;

select *
  from dolgooz2
 where oazon = 10;

update dolgozo2
   set
   fizetes = fizetes + 1000
 where oazon = 10;

begin
   update dolgozo2
      set
      fizetes = fizetes + 1000
    where oazon = 10;
  -- begin blockban automatikusan rollback történik
end;
/

declare
   cursor cursl is
   select *
     from dolgozo2
    where oazon = 10;
   rec cursl%rowtype;
begin
   for rec in cursl loop
      update dolgozo2
         set
         fizetes = fizetes + 1000
       where dolgozo2.dkod = rec.dkod;
   end loop;
   commit;
end;
/

-- Írjunk meg egy procedúrát, amelyik megnöveli 1-gyel azoknak a dolgozóknak a fizetését, akiknek a fizetési kategóriája ugyanaz, mint a procedúra peremétere.
-- A procedúra a módosítás után írja ki a módosított (új) fizetések átlagát két tizedes jegyre kerekítve.
create or replace procedure incr (
   k integer
) as
   cursor curs is
   select *
     from dolgozo2
     join fiz_kategoria
   on fizetes between also and felso
    where kategoria = k;
   rec      curs%rowtype;
   uj_atlag float := 0;
begin
   for rec in curs loop
      update dolgozo2
         set
         fizetes = fizetes + 1
       where dolgozo2.dkod = rec.dkod;
   end loop;
   commit;
   select avg(fizetes)
     into uj_atlag
     from dolgozo2;

   dbms_output.put_line('Átlag: ' || round(
      uj_atlag,
      2
   ));
end;
/

call incr(3);

select fizetes
  from dolgozo2
  join fiz_kategoria
on fizetes between also and felso
 where kategoria = 2;