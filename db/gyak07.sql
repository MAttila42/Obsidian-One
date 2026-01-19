-- Ullman
-- Vegyük 2012. február első hétfőjét, és adjuk meg, hogy összesen
-- hány darab telefonhívást kezdeményeztek a megelőző napon a Szentendrei 
-- primer központból.
SELECT SUM(darab)
FROM nikovits.hivas, nikovits.kozpont, nikovits.primer
WHERE hivas.kozp_azon_hivo = kozpont.kozp_azon 
    AND kozpont.primer = primer.korzet
    AND primer.varos = 'Szentendre'
    AND hivas.datum= next_day(to_date('2012.01.31', 'yyyy.mm.dd'), 'hétfő') - 1;
    
SELECT * FROM dba_clusters;
SELECT * FROM dba_clu_columns WHERE owner = 'NIKOVITS';
SELECT * FROM dba_cluster_hash_expressions WHERE owner = 'NIKOVITS';

-- Adjuk meg azokat a clustereket az adatbázisban, amelyeken még nincs egy tábla sem.
-- (owner, cluster_name)
SELECT owner, cluster_name
FROM dba_clusters
MINUS
SELECT owner, cluster_name
FROM dba_tables
WHERE cluster_name IS NOT NULL;

--Adjuk meg azokat a klasztereket, amelyeken legalább 2 tábla van.
SELECT owner, cluster_name, COUNT(*)
FROM dba_tables
WHERE cluster_name IS NOT NULL
GROUP BY owner, cluster_name
HAVING COUNT(*) >= 2;
