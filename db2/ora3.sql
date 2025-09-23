-- Melyek azok az objektumok, amelyek tényleges tárolást igényelnek, vagyis tartoznak hozzájuk adatblokkok?
select distinct object_type
  from dba_objects
 where data_object_id is not null;

-- Melyek azok az objektumok, amelyek nem igényelnek tényleges tárolást, vagyis nem tartoznak hozzájuk adatblokkok?
select distinct object_type
  from dba_objects
 where data_object_id is null;

-- Metszet
select distinct object_type
  from dba_objects
 where data_object_id is not null
intersect
select distinct object_type
  from dba_objects
 where data_object_id is null;

-- Adjuk meg azoknak a tábláknak a nevét, amelyeknek az 1. és 4. oszlopa is VARCHAR2 típusú.
select owner,
       table_name
  from dba_tab_columns
 where column_id = 1
   and data_type = 'VARCHAR2'
intersect
select owner,
       table_name
  from dba_tab_columns
 where column_id = 4
   and data_type = 'VARCHAR2';
  
-- Hol vannak a NIKOVITS felhasználó SZALLIT táblájának az adatai tárolva?
select *
  from dba_data_files
 where file_id in (
   select distinct file_id
     from dba_extents
    where owner = 'NIKOVITS'
      and segment_name = 'SZALLIT'
);

-- Adjuk meg adatfájlonként, hogy az egyes adatfájlokban mennyi a foglalt hely összesen.
-- (fájlnév, fájl_méret, foglalt_hely)
select file_name,
       f.bytes,
       e.ex_size,
       e.ex_size / f.bytes * 100 as percent
  from dba_data_files f,
       (
          select file_id,
                 sum(bytes) ex_size
            from dba_extents
           group by file_id
       ) e
 where f.file_id = e.file_id;

-- Melyik két felhasználó objektumai foglalják összesen a legtöbb helyet az adatbázisban?
select owner,
       sum(bytes)
  from dba_segments
 group by owner
 order by 2 desc
 fetch first 2 rows only;

-- Van-e NIKOVITS felhasználónak olyan táblája, amelyik több adatfájlban is helyet foglal?
select segment_name,
       count(distinct file_id) files
  from dba_extents
 where owner = 'NIKOVITS'
   and segment_type = 'TABLE'
 group by segment_name
having count(distinct file_id) > 1;

-- Hány összefüggő szabad terület van a 'users01.dbf' adatfájlban?
-- Mekkora ezek összmérete?
select count(*),
       sum(bytes)
  from dba_free_space
 where file_id = (
   select file_id
     from dba_data_files
    where file_name like '%users01.dbf'
);

-- Hány százalékban foglaltak az adatfájlok?
select file_name,
       f.bytes,
       e.ex_size,
       e.ex_size / f.bytes * 100 as percent
  from dba_data_files f,
       (
          select file_id,
                 sum(bytes) ex_size
            from dba_extents
           group by file_id
       ) e
 where f.file_id = e.file_id;

select d.file_id,
       sum(e.bytes) / d.bytes * 100
  from dba_data_files d,
       dba_extents e
 where d.file_id = e.file_id
 group by d.file_id,
          d.bytes;

-- Melyik táblatéren van az ORAUSER felhasználó DOLGOZO táblája?
select tablespace_name
  from dba_tables
 where owner = 'ORAUSER'
   and table_name = 'DOLGOZO';