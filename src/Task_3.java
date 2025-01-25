import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Task_3 {
    public static void main(String[] args) {
        List<Integer> collectNum = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 15, 25, 5));
        int collectNumSum = collectNum.stream().reduce(0, Integer::sum);
        System.out.println(collectNumSum);
    }
}
