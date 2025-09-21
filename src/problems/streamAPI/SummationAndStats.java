package problems.streamAPI;

import java.util.Arrays;
import java.util.List;

//Calculate the total and average salary of all employees.
public class SummationAndStats {
    public static void main(String[] args) {
        List<Double> salaries = Arrays.asList( 50000.0, 45387.0, 637493.9);
        double totalSalaries = salaries.stream().mapToDouble(Double::doubleValue).sum();
        System.out.println("Total Salaries if it is integer "+totalSalaries);
        // if the salaries  in Integer
        List<Integer> salariesInt = Arrays.asList( 50000, 45387, 637493);
        int totalSalariesInt = salariesInt.stream().mapToInt(Integer::intValue).sum();
        System.out.println("Total Salaries if it is integer "+totalSalariesInt);

        double averageSalary = salaries.stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0);

      // System.out.println("Total Salary: $" + totalSalaries);
        System.out.println("Average Salary: $" + averageSalary);
    }
}
