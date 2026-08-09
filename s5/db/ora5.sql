select rowid,
       dolgozo.*
  from dolgozo;

select rowid,
       dbms_rowid.rowid_object(rowid) adatobj,
       dbms_rowid.rowid_relative_fno(rowid) fajl,
       dbms_rowid.rowid_block_number(rowid) blokk,
       dbms_rowid.rowid_row_number(rowid) sor,
       dolgozo.*
  from dolgozo;

select *
  from dba_objects
 where object_id = 78322;
select *
  from dba_data_files;

select *
  from dba_indexes
 where owner = 'NIKOVITS'
   and index_name = 'EMP2';
select *
  from dba_ind_columns
 where index_owner = 'NIKOVITS'
   and index_name = 'EMP2';
select *
  from dba_ind_expressions
 where index_owner = 'NIKOVITS';

select *
  from dba_part_tables
 where subpartitioning_type is not null;

-- Adjuk meg azoknak a tablaknak a neveit, amelyeknek van csokkeno sorrendben indexelt oszlopa.
select table_owner,
       table_name,
       column_name
  from dba_ind_columns
 where descend = 'DESC'
 group by table_owner,
          table_name,
          column_name;

-- Adjuk meg azoknak az indexeknek a nevet, amelyek legalabb 9 oszloposak. (vagyis a tablanak legalabb 9 oszlopat vagy egyeb kifejezeset indexelik)
select index_owner,
       index_name,
       count(*)
  from dba_ind_columns
 group by index_owner,
          index_name
having count(*) >= 9;

-- Irjunk egy PL/SQL procedurat, amelyik a paramterul kapott tablara vonatkozoan kiirja a tabla indexeit es azok meretet bajtban. Az indexeket abc sorrendben, kulon sorban kell kiirni, a meretet szokozzel levalasztva az index nevetol igy:
-- INDEX1: 1234
-- INDEX2: 5678
-- create or replace procedure list_indexes(p_owner varchar2, p_table varchar2)
-- Teszteles:
-- set serveroutput on
-- execute list_indexes('NIKOVITS', 'customers');
-- execute list_indexes('NIKOVITS', 'emp');

-- Hozzunk letre egy indexet a dolgozo tabla oazon oszlopara dolgozo_oazon neven.
select *
  from dolgozo;

create index dolgozo_oazon on
   dolgozo (
      oazon
   );