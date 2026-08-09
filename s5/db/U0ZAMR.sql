-- 5. Feladat

    SELECT TABLE_NAME
    FROM DBA_TAB_COLUMNS
    WHERE OWNER = 'NIKOVITS' AND DATA_TYPE = 'NUMBER'
    GROUP BY owner, TABLE_NAME
    HAVING COUNT(*) = 2
    INTERSECT
    SELECT TABLE_NAME
    FROM DBA_TAB_COLUMNS
    WHERE OWNER = 'NIKOVITS' AND DATA_TYPE = 'DATE'
    GROUP BY owner, TABLE_NAME
    HAVING COUNT(*) = 2
    ;

-- 6. Feladat

    SELECT TABLESPACE_NAME
    FROM DBA_SEGMENTS
    WHERE SEGMENT_TYPE = 'INDEX'
    GROUP BY TABLESPACE_NAME
    ORDER BY COUNT(*)
    FETCH FIRST 1 ROWS ONLY
    ;

-- 7. Feladat

    SELECT DISTINCT owner
    FROM DBA_EXTENTS
    WHERE SEGMENT_TYPE = 'TABLE'
    GROUP BY owner, SEGMENT_NAME
    HAVING COUNT(DISTINCT file_id) = 3;

-- 8. Feladat

    SELECT owner, INDEX_NAME
    FROM DBA_INDEXES
    NATURAL JOIN DBA_IND_COLUMNS
    WHERE INDEX_TYPE = 'FUNCTION-BASED NORMAL'
    GROUP BY owner, INDEX_NAME
    HAVING COUNT(*) = 2
    ;

-- 9. Feladat


-- 10. Feladat

    CREATE OR REPLACE PROCEDURE table_col_types(t_owner VARCHAR2, t_name VARCHAR2) IS
        CURSOR curs IS
            SELECT *
            FROM DBA_TAB_COLUMNS
            WHERE UPPER(OWNER) = UPPER(t_owner) AND UPPER(TABLE_NAME) = UPPER(t_name)
            ORDER BY COLUMN_NAME;
        rec curs%rowtype;
    BEGIN
        FOR rec IN curs LOOP
            dbms_output.put_line(rec.COLUMN_NAME || ': ' || rec.DATA_TYPE);
        END LOOP;
    
    END;
    /

