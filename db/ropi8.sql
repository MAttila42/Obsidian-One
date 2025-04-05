create view o20 as
   select dnev,
          fizetes,
          belepes
     from dolgozo
     join fiz_kategoria
   on fizetes between also and felso
    where oazon = 20
      and kategoria = 4;