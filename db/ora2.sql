create table osztaly
   as
      select *
        from kotroczo.osztaly;

select *
  from syn1;
select *
  from dba_objects
 where object_name = 'SZ1';
select *
  from dba_synonyms
 where synonym_name = 'SZ1';
select *
  from dba_objects
 where object_name = 'ATLAG';
select *
  from dba_views
 where view_name = 'ATLAG';
select "ATLAG"
  from nikovits.atlag_koltseg;
select *
  from dba_objects
 where object_name = 'ATLAG_KOLTSEG'
   and owner = 'NIKOVITS';
select *
  from dba_views
 where view_name = 'ATLAG_KOLTSEG'
   and owner = 'NIKOVITS';
select sum(ossz_fiz) / count(*) atlag
  from osztaly_osszfiz;
select *
  from dba_objects
 where object_name = 'OSZTALY_OSSZFIZ'
   and owner = 'NIKOVITS';
select *
  from dba_views
 where view_name = 'OSZTALY_OSSZFIZ'
   and owner = 'NIKOVITS';
select onev,
       sum(fizetes) ossz_fiz
  from dolgozo d,
       osztaly o
 where d.oazon = o.oazon
 group by onev;

select *
  from dba_data_files;
select *
  from dba_segments;

-- create database link ullmandb
--    connect to "X5TGH1" identified by "__secret__"
-- using 'ullman.inf.elte.hu:1521/ullman';

select *
  from dolgozo@ullmandb d,
       osztaly o
 where d.oazon = o.oazon;

-- Kik azok a felhasználók, akiknek több mint 40 táblájuk van, de maximum 37 indexük van?
select distinct owner
  from dba_objects
 where object_type = 'TABLE'
 group by owner
having count(*) > 40
minus
select distinct owner
  from dba_objects
 where object_type = 'INDEX'
 group by owner
having count(*) > 37;

-- Adjuk meg azoknak a tábláknak a nevét, amelyeknek legalább 8 darab dátum típusú oszlopa van!
select owner,
       table_name
  from dba_tab_columns
 where data_type = 'DATE'
 group by owner,
          table_name
having count(*) > 8;

-- Írjunk egy PL/SQL procedúrát, amely paraméterül kapott karakterlánc alapján kiírja azoknak a tábláknak a nevét és tulajdonosát, amelyek az adott karakterlánccal kezdődnek. (Ha a paraméter kisbetűs, akkor is működjön!)
-- execute table_print('z')
create or replace procedure table_print (
   p_kar varchar2
) is
   cursor curs is
   select owner,
          table_name
     from dba_tables
    where upper(table_name) like upper(p_kar)
                                 || '%';
   rec curs%rowtype;
begin
   open curs;
   loop
      fetch curs into rec;
      exit when curs%notfound;
      dbms_output.put_line(rec.owner
                           || ' - '
                           || rec.table_name);
   end loop;
   close curs;
end;
/