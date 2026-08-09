select * from dolgozo;

select file_name
  from dba_data_files
 where file_id in (
   select dbms_rowid.rowid_relative_fno(rowid) file_id
     from dolgozo
    where dkod = 7839
);