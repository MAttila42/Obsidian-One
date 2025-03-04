select ascii(substr(
   dnev,
   1,
   1
)) as ascii_code
  from dolgozo d,
       osztaly o
 where d.oazon = o.oazon
   and o.telephely = 'CHICAGO'
   and d.belepes > to_date('1981.06.01','YYYY.MM.DD');