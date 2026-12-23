use mydb;

create table departments(
    dept_id int PRIMARY KEY, -- HR,IT,Engineer,Management
    dept_name varchar(50)
);

create table employees(
    emp_id int PRIMARY KEY,
    emp_name varchar(50),
    salary int,
    dept_id int,
    FOREIGN KEY (dept_id) REFERENCES departments(dept_id)
);

insert into departments values
(1, 'HR'),
(2, 'IT'),
(3, 'Engineer'),
(4, 'Management');

insert into employees values
     (101,'Muzeeb',20000,3),
     (102,'Ruthvik',30000,2),
     (103,'Gopi',22000,3),
     (104,'Reshma',15000,1),
     (105,'Akhila',12000,4),
     (106,'Manohar',28000,2);

select * from departments;
select * from employees;


