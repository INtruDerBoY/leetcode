# Write your MySQL query statement below
select d.name as Department,e.name as Employee,e.salary as Salary from Employee as e join Department as d 
on d.id=e.departmentId where e.salary = (select max(e2.salary) from Employee as e2 WHERE e2.departmentId = e.departmentId);