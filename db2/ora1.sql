select table_name,
       tablespace_name
  from user_tables;
select *
  from user_tables;

select sequence_name,
       min_value,
       max_value,
       increment_by
  from all_sequences
 where sequence_owner in ( 'MDSYS',
                           'XDB' );

create table dolgozo
   as
      select *
        from kotroczo.dolgozo;

create or replace view v1 as
   select oazon,
          avg(fizetes) avg_fiz
     from dolgozo
    group by oazon;

select *
  from dolgozo;
select *
  from v1;

select view_name,
       text
  from dba_views
 where owner = 'X5TGH1'
   and view_name = 'V1';

create or replace synonym syn1 for v1;
select *
  from syn1
 where oazon > 10;

select *
  from dba_synonyms
 where owner = 'X5TGH1'
   and synonym_name = 'SYN1';

create sequence seq1 minvalue 1 maxvalue 100 increment by 5 start with 50 cycle;

select *
  from dba_sequences
 where sequence_name = 'SEQ1';

select owner,
       object_name,
       object_id,
       object_type
  from dba_objects
 where owner = 'X5TGH1';

select *
  from dba_indexes;
describe dba_indexes;

select *
  from dba_tab_columns
 where owner = 'X5TGH1'
   and table_name = 'DOLGOZO';

create table dolgozo2
   as
      select *
        from dolgozo;
select *
  from dba_tables
 where owner = 'X5TGH1'
   and table_name = 'DOLGOZO2';
analyze table dolgozo2 compute statistics;
analyze table dolgozo2 delete statistics;

-- 1. Feladat
-- Milyen típusú objektumai vannak a NIKOVITS nevű felhasználónak az adatbázisban?
select distinct object_type
  from dba_objects
 where owner = 'NIKOVITS';

-- 2. Feladat
-- Hány különböző típusú objektum van nyílvántartva az adatbázisban?
select count(distinct object_type)
  from dba_objects;

-- 2. Feladat
-- Kik azok a felhasználók, akiknek van nézete, de nincs triggere?
select distinct owner
  from dba_objects
 where object_type = 'VIEW'
minus
select distinct owner
  from dba_objects
 where object_type = 'TRIGGER';


create table gyak1_20250909 (
   d date
);
insert into gyak1_20250909 values ( sysdate );
commit;