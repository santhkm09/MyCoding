package problems.streamAPI;

import org.w3c.dom.ls.LSOutput;

import java.util.*;
import java.util.stream.Collectors;

// Find the products with the highest price of list of products
class Prod {
    private String name;
    private int price;
    private String type;
    public String getType() {
        return type;
    }

    // Constructor
    public Prod(String name, int price, String type) {
        this.name = name;
        this.price = price;
        this.type = type;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Prod{name='" + name + "', price=" + price + "}";
    }
}
public class SortingbyNameandPrice{

    public static void main(String[] args) {
        List<Prod> prodList = Arrays.asList(
                        new Prod("samsung", 2000, "mobile"),
                        new Prod("iphone", 1000, "mobile"),
                         new Prod("pixcel", 700, "mobile"),
                        new Prod("Dell", 700, "laptop"),
                         new Prod("Lenovo", 700, "laptop")
        );
        Prod maxprod= prodList.stream()
                .max(Comparator.comparingInt(Prod::getPrice))
                .orElseThrow(()-> new RuntimeException("No Products available")) ;

        System.out.println("Max product is "+maxprod.getName() );

        System.out.println("------sorting by price ---------");
       List<String> sortProd = prodList.stream()
               .sorted(Comparator.comparing(Prod::getName))
               .map(Prod::getName)
               .collect(Collectors.toList());
       sortProd.forEach(System.out::println);
        System.out.println("---------------");
        Map<String, List<Prod>> groupby = prodList.stream()
                .collect(Collectors.groupingBy(Prod::getType));
       groupby.forEach((type, Prod)-> System.out.println("Products by type "+ type + " " +Prod));

        Set<Integer> seenPrices = new HashSet<>();
        Set<Integer> duplicatePrices = prodList.stream()
                .map(Prod::getPrice) // Extract prices
                .filter(price -> !seenPrices.add(price)) // Identify duplicates
                .collect(Collectors.toSet()); // Collect duplicates
                seenPrices.forEach(System.out::println);

        System.out.println("Duplicate prices: " + duplicatePrices);

        // Optional: Find the products with duplicate prices
        List<Prod> productsWithDuplicatePrices = prodList.stream()
                .filter(prod -> duplicatePrices.contains(prod.getPrice()))
                .collect(Collectors.toList());
        System.out.println("Products with duplicate prices:");
        productsWithDuplicatePrices.forEach(System.out::println);


    }



}
