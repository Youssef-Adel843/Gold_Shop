create database AAST;
use AAST
create table clients(
c_id int primary key,
c_name varchar(30),
c_birth date,
c_city varchar(40),
em_id int,
)
create table client_phone(
clientId int,
phone int,
primary key(clientId,phone),
foreign key(clientId) references clients(c_id)
)
create table accounts(
aNumber int primary key,
aOpenDate date,
aBalance float,
aStatus varchar(10),
aType varchar(10),
clientAcc int,
bInfo int,
foreign key(clientAcc) references clients(c_id),
)
create table trensactions(
tId int,
tExpiryDate date,
tAmount float,
tStatus varchar(10),
checker int,
maker int,
clientInfo int,
accInfo int
)

alter table trensactions
add constraint accountForeignKey
foreign key(accInfo) references accounts(aNumber);

alter table trensactions
add constraint Pkey
primary key(tId);

exec sp_rename 'trensactions.tId','ID','column';
