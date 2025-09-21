package problems.collections;

import java.util.*;

public class ListExample {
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
        ListExample.Student student1 = new ListExample.Student("Henry",67892346);
        ListExample.Student student2 = new ListExample.Student("Sam",873532346);
        ListExample.Student student3 = new ListExample.Student("Thomas",978923432);
        List<ListExample.Student> studentList = new ArrayList<>();

        studentList.add(student1);
        studentList.add(student2);
        studentList.add(student3);

        Iterator<ListExample.Student> iterator = studentList.iterator();
        while(iterator.hasNext()){
            ListExample.Student student = iterator.next();
            System.out.println(student);
        }
        System.out.println("list------------");
        for(ListExample.Student stud : studentList){
            System.out.println(stud);
        }

    }
}
