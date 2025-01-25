import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Task_5 {
    public static void main(String[] args) {
        Arrays listString = null;
        List<String> abcString;
        abcString = listString.stream().sorted(String::compareToIgnoreCase).limit(5).collect(Collectors.toUnmodifiableList());
        System.out.println(abcString);


    }
}
