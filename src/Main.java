import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<String>words= Arrays.asList(
                "masa","tv","skaf","kitab","qelem","programming"
        );

        List<String> longwords= words.stream()
                .filter(word-> word.length()>5)
                .toList();

        int count=longwords.size();

        double average=longwords.stream()
                .mapToInt(String::length)
                        .average().getAsDouble();

        System.out.println(average);
        System.out.println(count);
        System.out.println(longwords);
    }
}