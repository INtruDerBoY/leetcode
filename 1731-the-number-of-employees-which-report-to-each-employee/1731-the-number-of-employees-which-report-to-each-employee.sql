select em.employee_id,em.name,count(e.reports_to) as reports_count,round(avg(e.age),0) as average_age
from Employees as e join Employees as em 
on e.reports_to=em.employee_id
group by employee_id
order by employee_id;













