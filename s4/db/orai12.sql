-- Írjunk procedúrát, amelyik a paraméterében kapott számra külön sorokba kiírja annak reciprokát, négyzetgyökét és faktoriálisát. Ha bármelyik nem értelmezhető vagy túlcsordulást okoz, akkor erre a részre írja ki a kapott hibakódot. (SQLCODE).
create or replace procedure szamok (
   n number
) as
   r number;
   s number;
   f integer := 1;
begin
   dbms_output.put_line('Szám: ' || n);
   begin
      r := 1 / n;
      dbms_output.put_line('Reciproka: ' || r);
   exception
      when others then
         dbms_output.put_line('Reciprok hiba: ' || sqlcode);
   end;

   begin
      s := sqrt(n);
      dbms_output.put_line('Négyzetgyöke: ' || s);
   exception
      when others then
         dbms_output.put_line('Négyzetgyök hiba: ' || sqlcode);
   end;

   begin
      for i in 2..n loop
         f := f * i;
      end loop;
      dbms_output.put_line('Faktoriálisa: ' || f);
   exception
      when others then
         dbms_output.put_line('Faktoriális hiba: ' || sqlcode);
   end;
end;
/

call szamok(16);


create or replace procedure curs_upd (
   p_azon integer
) as
   cursor curs is
   select dnev,
          fizetes,
          regexp_count(
             upper(dnev),
             '[AEIOU]'
          ) db
     from dolgozo
    where oazon = p_azon;
   rec curs%rowtype;
begin
   for rec in curs loop
      update dolgozo2
         set
         fizetes = fizetes + ( rec.db * 100 )
       where dnev = rec.dnev;
      dbms_output.put_line(rec.dnev
                           || ': '
                           ||(rec.fizetes +(rec.db * 100)));
   end loop;
   rollback;
end;
/

execute curs_upd(10);


create or replace function count_workdays (
   p_start date,
   p_end   date
) return number as
   db       number := 0;
   aktualis date := p_start;
begin
   while aktualis <= p_end loop
      if to_char(
         aktualis,
         'D'
      ) not in ( 'Szombat',
                 'Vasárnap' ) then
         db := db + 1;
      end if;
   end loop;
end;
/