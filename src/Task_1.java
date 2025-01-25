import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


public class Task_1 {
    public static void main(String[] args) {
        List<Integer> number = new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,9,10, 11, 12, 13, 14, 15));
        List<Integer> evenNumber = number.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());
        for (int i : evenNumber){
            System.out.println(i);
    }
    }
}
