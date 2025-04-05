describe dolgozo;

drop view oszt10;

create or replace view oszt10 as
   select dnev,
          fizetes
     from dolgozo
    where oazon = 10;

select *
  from oszt10;

describe oszt10;

-- PLSQL
declare begin
   null;
end;
/

declare
   message varchar2(20) := 'Hello variable!';
begin
   dbms_output.put_line(message);
   dbms_output.put_line('Hello World!');
end;
/

-- Típusok
declare
   num1  integer;
   num2  real;
   num3  double precision;
   num4  numeric;
   char1 char(10);
   char1 varchar(20);
   char1 long;
   bool  boolean;
   datum date;
begin
   null;
end;
/

-- Deklaráció
declare
   a integer := 10;
   b integer := 20;
   c integer;
begin
   c := a + b;
   dbms_output.put_line('Value of c: ' || c);
end;
/

-- SQL lekérdezések tárolása változókban
declare
   my_dkod    dolgozo.dkod%type := 7839;
   my_dnev    dolgozo.dnev%type;
   my_fizetes dolgozo.dnev%type;
begin
   select dnev,
          fizetes
     into
      my_dnev,
      my_fizetes
     from dolgozo
    where dkod = my_dkod;

   dbms_output.put_line('Név: '
                        || my_dnev
                        || ' - Fizetés: '
                        || my_fizetes);
end;
/

declare
   my_dkod    dolgozo.dkod%type := 7839;
   my_dolgozo dolgozo%rowtype;
begin
   select *
     into my_dolgozo
     from dolgozo
    where dkod = my_dkod;

   dbms_output.put_line('Név: '
                        || my_dolgozo.dnev
                        || ' - Fizetés: '
                        || my_dolgozo.fizetes);
end;
/

-- Vezérlési szerkezetek
declare begin
   for i in 0..10 loop
      if i < 5 then
         dbms_output.put_line(i || ' kisebb, mint 5');
      elsif i = 5 then
         dbms_output.put_line(i || ' az 5');
      else
         dbms_output.put_line(i || ' nagyobb, mint 5');
      end if;
   end loop;
end;
/

declare
   i integer := 0;
begin
   while i <= 10 loop
      if i < 5 then
         dbms_output.put_line(i || ' kisebb, mint 5');
      elsif i = 5 then
         dbms_output.put_line(i || ' az 5');
      else
         dbms_output.put_line(i || ' nagyobb, mint 5');
      end if;
      i := i + 1;
   end loop;
end;
/