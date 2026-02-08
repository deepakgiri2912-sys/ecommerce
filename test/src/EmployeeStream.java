import java.util.*;
import java.util.stream.Collectors;

public class EmployeeStream {

    List<Employee> employees=new ArrayList<>();

    Employee empData =  employees.stream().max(Comparator.comparing(Employee::getSalary)).get();

   // 41. Employee with highest salary
   Employee emp =
           employees.stream()
                   .max(Comparator.comparing(Employee::getSalary))
                   .get();

   // 42. Group employees by department

    Map<String, List<Employee>> byDept =
            employees.stream()
                    .collect(Collectors.groupingBy(Employee::getDepartment));

//43. Average salary per department
Map<String, Double> avgSalary =
        employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.averagingDouble(Employee::getSalary)));






//47. Sort objects by multiple fields
List<Employee> sorted =
        employees.stream()
                .sorted(Comparator.comparing(Employee::getDepartment)
                        .thenComparing(Employee::getSalary))
                .toList();


    //49. Convert list to Map
    Map<Integer, String> map =
            employees.stream()
                    .collect(Collectors.toMap(
                            Employee::getId,
                            Employee::getName));



}
