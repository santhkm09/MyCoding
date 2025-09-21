package problems.coding.leetcode.strings;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

class Car {
    public void drive() {
        System.out.println("Driving...");
    }
    private String model = "Tesla";
}
public class Test {



    public static void main(String[] args) throws Exception{
        Car car = new Car();
        Method method =Car.class.getMethod("drive");
      Field field=  Car.class.getDeclaredField("model"); // Access the private field using reflection
        field.setAccessible(true); //// Make it accessible
        System.out.println( );
    }
}
