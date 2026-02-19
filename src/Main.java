import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        System.out.println("A.");

        System.out.println("Original List: " + numbers);
        System.out.println("Even Numbers List: "
                + EvenNumberFilter.filterEvenNumbers(numbers));

        System.out.println("B.");

        List<Integer> emptyList = Collections.emptyList();

        System.out.println("Original List: " + emptyList);
        System.out.println("Even Numbers List: "
                + EvenNumberFilter.filterEvenNumbers(emptyList));

        System.out.println("C.");

        List<Integer> oddList = Arrays.asList(1, 3, 5, 7);

        System.out.println("Original List: " + oddList);
        System.out.println("Even Numbers List: "
                + EvenNumberFilter.filterEvenNumbers(oddList));
    }
}
