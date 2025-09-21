package problems.streamAPI;

import java.util.*;
import java.util.stream.Collectors;

// You have a list of employees, and you need to filter out employees with salaries greater
//than $50,000 and collect their names into a list.
public class EmployeeSalary {
        public static class Employee{
            String name;

            public String getName() {
                return name;
            }

            public Integer getSalary() {
                return salary;
            }

            Integer salary;

            public Employee(String name, Integer salary) {
                this.name = name;
                this.salary = salary;
            }


        }

    public static void main(String[] args) {
            Employee employee1 = new Employee("Sam", 65000);
            Employee employee2 = new Employee("Ross", 75000);
            Employee employee3 = new Employee("Tom", 35000);
        Employee employee4 = new Employee("Ronaldo", 77000);

            List<Employee> employeeList = new ArrayList<>();
            employeeList.add(employee1);
             employeeList.add(employee2);
            employeeList.add(employee3);
            employeeList.add(employee4);
           List<String> employeeNames =  employeeList.stream().filter(emp -> emp.salary>50000)
                   .map(empname -> empname.name)
                   .collect(Collectors.toList());
        System.out.println(employeeNames);
        // Second highest salary
        List<String> empSalary = employeeList.stream()
                .map(Employee :: getSalary)
                .distinct()
                .sorted(Comparator.reverseOrder()) // Sorting reverse order
                .skip(1)
                .findFirst()
                        .map(secondHighest -> employeeList.stream()
                                .filter(emp-> emp.getSalary()== secondHighest)
                                .map(Employee:: getName)
                                .collect(Collectors.toList()))
                                .orElse(Collections.emptyList());
        System.out.println(empSalary);

        //highest salary
        Optional<Integer> maxSalary = employeeList.stream()
                .map(Employee::getSalary)      // extract salaries
                .max(Integer::compareTo);      // find max

        System.out.println(maxSalary.orElse(0));

        //Using Reduce
        Integer maxSalary2 = employeeList.stream()
                .map(Employee::getSalary)
                .reduce(Integer::max)
                .orElse(0);

        System.out.println(maxSalary2);



    }
}

/// FIlter and Count
/// Count the number of transactions greater than $10,000.

   /* long count = transactions.stream()
            .filter(txn -> txn.getAmount() > 10000)
            .count();

System.out.println("Number of high-value transactions: " + count);

    */