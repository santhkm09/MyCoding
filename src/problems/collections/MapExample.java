package problems.collections;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class MapExample {

    public static class Student {
        String name;
        Integer number;

        @Override
        public String toString() {
            return "Student{" +
                    "name='" + name + '\'' +
                    ", number=" + number +
                    '}';
        }

        public Student(String name, Integer number){
            this.name=name;
            this.number= number;
        }

    }

    public static void main(String[] args) {
        MapExample.Student student1 = new MapExample.Student("Henry",67892346);
        MapExample.Student student2 = new MapExample.Student("Sam",873532346);
        MapExample.Student student3 = new MapExample.Student("Thomas",978923432);
        HashMap<String, Student> studentMap = new HashMap<>();

        studentMap.put(student1.name,student1);
        studentMap.put(student2.name,student2);
        studentMap.put(student3.name,student3);

        Iterator<Map.Entry<String,Student>> iterator = studentMap.entrySet().iterator();
        System.out.println("---using iterator keys and values-----");
        while(iterator.hasNext()){
            Map.Entry<String, Student> entry = iterator.next();
            System.out.println(entry.getKey());
            System.out.println(entry.getValue());
        }
        System.out.println("---using (next) iterator keys and values-----");   /// this doesnt work
        Set<Map.Entry<String, Student>> entrySet = studentMap.entrySet();
        Iterator<Map.Entry<String,Student>> iterator2 = entrySet.iterator();
        while (iterator.hasNext()){
            System.out.println(iterator2.next());
        }

        System.out.println("----using for loop---");
        for(Map.Entry<String, Student> entrymap : studentMap.entrySet()){
            System.out.println(entrymap.getValue());
        }

        System.out.println("using for loop for keys");
        for(String keys : studentMap.keySet()){
            System.out.println(keys);
        }

        System.out.println("----values iterating-------");
        Iterator<Student> valueIterator = studentMap.values().iterator();
        while(valueIterator.hasNext()){
            System.out.println(valueIterator.next());
        }

        System.out.println("-----keys iterating-------");
        Iterator<String> keysIterating = studentMap.keySet().iterator();

        while (keysIterating.hasNext()){
            System.out.println(keysIterating.next());
        }



    }
}