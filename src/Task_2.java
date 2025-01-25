import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Task_2 {
    public static void main(String[] args) {
        List<String> listString = new ArrayList<>(Arrays.asList("ваня", "коля", "женя", "рома", "саша", "даня"));
        List<String> listStringToUppercase = listString.stream().map(n -> n.toUpperCase()).collect(Collectors.toUnmodifiableList());
        System.out.println(listStringToUppercase);

    }
}
