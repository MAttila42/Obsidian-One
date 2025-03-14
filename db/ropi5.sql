select max(count(*))
  from dolgozo
 where fonoke is not null
 group by fonoke;