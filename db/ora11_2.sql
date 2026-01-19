   set transaction isolation level serializable;

select *
  from tr;
select *
  from tr2;

update tr2
   set
   a = a + 1;

commit;
