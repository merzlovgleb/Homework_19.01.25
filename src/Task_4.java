import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Task_4 {
    public static void main(String[] args) {
        List<Integer> listNumForSearch = new ArrayList<>(Arrays.asList(1, 1, 2, 2, 3, 4, 5, 5, 6, 7, 8));
        List<Integer> uniqueNumList = listNumForSearch.stream().distinct().collect(Collectors.toUnmodifiableList());
        for (int i : uniqueNumList) {
            System.out.println(i);

        }
    }
}
