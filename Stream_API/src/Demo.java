import java.util.List;

public class Demo {
    static void main(String[] args) {
        List<Integer> list = List.of(10, 15, 20, 25);
        list.stream().filter(n -> n % 2 == 0).forEach(System.out::println);
    }
}
