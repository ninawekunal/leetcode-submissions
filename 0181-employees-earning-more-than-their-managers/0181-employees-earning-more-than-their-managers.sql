/* Write your PL/SQL query statement below */
select b.name AS "Employee" from employee a, employee b where a.id=b.managerId AND b.salary>a.salary;




