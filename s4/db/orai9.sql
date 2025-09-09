-- Procedúrák és függvények

create or replace procedure hello as
begin
   dbms_output.put_line('Hello World!');
end;
/

-- Futtatás

-- 1.
call hello();

-- 2.
execute hello;

-- 3.
begin
   hello;
   hello();
end;
/


create or replace procedure osszeadas (
   a integer,
   b integer
) as
   eredmeny integer;
begin
   eredmeny := a + b;
   dbms_output.put_line('Eredmény: ' || eredmeny);
end;
/

call osszeadas(
   5,
   10
);

execute osszeadas(5, 10);


create or replace procedure osszeadas2 (
   a        integer,
   b        integer,
   eredmeny out integer
) as
begin
   eredmeny := a + b;
end;
/

declare
   eredmeny integer;
begin
   osszeadas2(
      5,
      10,
      eredmeny
   );
   dbms_output.put_line('Eredmény: ' || eredmeny);
end;
/


create or replace procedure negyzet (
   x in out integer
) as
begin
   x := x * x;
end;
/

declare
   szam integer := 5;
begin
   negyzet(szam);
   dbms_output.put_line('Négyzet: ' || szam);
end;
/


create or replace function osszeadas_fn (
   a integer,
   b integer
) return integer as
   osszeg integer;
begin
   osszeg := a + b;
   return osszeg;
end;
/

select osszeadas_fn(
   5,
   20
)
  from dual;

declare
   szam integer;
begin
   szam := osszeadas_fn(
      10,
      20
   );
   dbms_output.put_line('Összeg: ' || szam);
end;
/