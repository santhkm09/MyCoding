package problems.streamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Students {
    private String name;
    private String grade;

    public Students(String name, String grade) {
        this.name = name;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public String getGrade() {
        return grade;
    }
}
public class GroupingByGrades {
    public static void main(String[] args) {
        List<Students> studentList = Arrays.asList(
                new Students("Tom","A"),
                new Students("Ross","B"),
                new Students("Sam","B"),
                new Students("Shan","A"),
                new Students("Henry","C"),
                new Students("Peter","C")
        );
       // studentList.forEach(student -> System.out.println(student));
        Map<String, List<Students>> groupedByGrade = studentList.stream()
                .collect(Collectors.groupingBy(Students::getGrade));
        // .collect(Collectors.groupingBy(student -> student.getGrade()));
        System.out.println("---"+groupedByGrade);
        groupedByGrade.forEach((grade, studentLists) -> {
            System.out.println("Grade "+ grade + ":");
            studentLists.forEach(student -> System.out.println(" "+ student.getName()));
        });
    }
}
/*
class Product {
    String category;
    int price;

    Product(String category, int price) {
        this.category = category;
        this.price = price;
    }
}
public class GroupingWithSum {
    public static void main(String[] args) {
        List<Product> products = List.of(
            new Product("Electronics", 500),
            new Product("Electronics", 700),
            new Product("Clothing", 100),
            new Product("Clothing", 200)
        );

        // Sum prices by category
        Map<String, Integer> totalPrices = products.stream()
            .collect(Collectors.groupingBy(p -> p.category, Collectors.summingInt(p -> p.price)));

        System.out.println(totalPrices); // Output: {Electronics=1200, Clothing=300}
    }
 */
