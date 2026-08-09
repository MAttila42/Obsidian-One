DROP TABLE plan_table;
create table PLAN_TABLE (
        statement_id       varchar2(30),
        plan_id            number,
        timestamp          date,
        remarks            varchar2(4000),
        operation          varchar2(30),
        options            varchar2(255),
        object_node        varchar2(128),
        object_owner       varchar2(30),
        object_name        varchar2(30),
        object_alias       varchar2(65),
        object_instance    numeric,
        object_type        varchar2(30),
        optimizer          varchar2(255),
        search_columns     number,
        id                 numeric,
        parent_id          numeric,
        depth              numeric,
        position           numeric,
        cost               numeric,
        cardinality        numeric,
        bytes              numeric,
        other_tag          varchar2(255),
        partition_start    varchar2(255),
        partition_stop     varchar2(255),
        partition_id       numeric,
        other              long,
        distribution       varchar2(30),
        cpu_cost           numeric,
        io_cost            numeric,
        temp_space         numeric,
        access_predicates  varchar2(4000),
        filter_predicates  varchar2(4000),
        projection         varchar2(4000),
        time               numeric,
        qblock_name        varchar2(30),
        other_xml          clob
);

EXPLAIN PLAN FOR
SELECT *
FROM dolgozo
WHERE dnev = 'KING';

SELECT * FROM plan_table;

SELECT plan_table_output FROM TABLE(dbms_xplan.display());

EXPLAIN PLAN FOR
SELECT SUM(fizetes)
FROM kotroczo.dolgozo
WHERE oazon = 10;

SELECT plan_table_output FROM TABLE(dbms_xplan.display());

SELECT * FROM dolgozo;
SELECT * FROM fiz_kategoria;
SELECT * FROM osztaly;

-- Adjuk meg azoknak az osztályoknak a neveit, amelyeknek van olyan dolgozója,
-- aki az 1-es fizetési kategóriába esik.
EXPLAIN PLAN FOR
SELECT DISTINCT onev
FROM dolgozo NATURAL JOIN osztaly CROSS JOIN fiz_kategoria
WHERE fizetes >= also AND  fizetes <= felso AND kategoria = 1;
SELECT plan_table_output FROM TABLE(dbms_xplan.display());

SELECT plan_table_output FROM TABLE(dbms_xplan.display());

EXPLAIN PLAN FOR
SELECT SUM(darab)
FROM nikovits.hivas, nikovits.kozpont, nikovits.primer
WHERE hivas.kozp_azon_hivo = kozpont.kozp_azon 
    AND kozpont.primer = primer.korzet
    AND primer.varos = 'Szentendre'
    AND hivas.datum + 1= next_day(to_date('2012.01.31', 'yyyy.mm.dd'), 'hétfő');
    
SELECT plan_table_output FROM TABLE(dbms_xplan.display());

EXPLAIN PLAN FOR
SELECT SUM(darab)
FROM nikovits.hivas, nikovits.kozpont, nikovits.primer
WHERE hivas.kozp_azon_hivo = kozpont.kozp_azon 
    AND kozpont.primer = primer.korzet
    AND primer.varos = 'Szentendre'
    AND hivas.datum = next_day(to_date('2012.01.31', 'yyyy.mm.dd'), 'hétfő') - 1;
    
SELECT plan_table_output FROM TABLE(dbms_xplan.display());


EXPLAIN PLAN FOR
SELECT /*+ full(d) full(o) full(f) ordered use_nl(o) use_nl(f) */ DISTINCT onev
FROM dolgozo d NATURAL JOIN osztaly o CROSS JOIN fiz_kategoria f
WHERE fizetes >= also AND  fizetes <= felso AND kategoria = 1;
SELECT plan_table_output FROM TABLE(dbms_xplan.display());

SELECT plan_table_output FROM TABLE(dbms_xplan.display());


-- SELECT STATEMENT +  + 
--   SORT + AGGREGATE + 
--     TABLE ACCESS + FULL + NIKOVITS.CIKK

EXPLAIN PLAN FOR
SELECT  SUM(suly) FROM nikovits.cikk;

SELECT plan_table_output FROM TABLE(dbms_xplan.display());

-- SELECT STATEMENT +  + 
--   SORT + AGGREGATE + 
--     TABLE ACCESS + BY INDEX ROWID + NIKOVITS.CIKK
--       INDEX + UNIQUE SCAN + NIKOVITS.C_CKOD

SELECT * FROM dba_ind_columns WHERE index_owner = 'NIKOVITS' AND index_name = 'C_CKOD';

EXPLAIN PLAN FOR
SELECT SUM(suly)
FROM nikovits.cikk
WHERE ckod = 10;

SELECT plan_table_output FROM TABLE(dbms_xplan.display());