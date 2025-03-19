update dolgozo2
   set
   fizetes = fizetes * 1.2
 where fonoke in (
   select dkod
     from dolgozo2
    where fonoke = (
      select dkod
        from dolgozo2
       where dnev = 'KING'
   )
);