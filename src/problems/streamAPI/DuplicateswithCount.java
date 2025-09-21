package problems.streamAPI;

        import java.util.Arrays;
        import java.util.List;
        import java.util.Map;
        import java.util.stream.Collectors;

public class DuplicateswithCount {
    public static void main(String[] args) {
        String name = new String("abc, bcd, aa, aa");
        List<String> list = Arrays.asList(name.split(","));
        Map<String, Long> map = list.stream()
                .collect(Collectors.groupingBy(s->s,Collectors.counting()));

       map.entrySet().stream()
               .filter(a->a.getValue()>1)
               .forEach(e-> System.out.println(e.getKey()+" "+ e.getValue()));
    }


}
