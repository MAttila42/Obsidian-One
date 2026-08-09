   set autocommit off;

create table tr (
   a number
);

insert into tr values ( 1 );

delete from tr;

commit;

select *
  from tr;
select *
  from tr2;

update tr
   set
   a = a + 1;

savepoint ketto;

rollback to ketto;

rollback;