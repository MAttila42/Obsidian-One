select distinct b.dnev
  from dolgozo b,
       dolgozo f
 where b.oazon != f.oazon
   and b.fonoke = f.dkod
 order by b.dnev desc;