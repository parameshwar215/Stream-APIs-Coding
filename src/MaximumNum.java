import java.util.Arrays;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.stream.IntStream;

public class MaximumNum {

    public void findMaximum(){
        int[] arr={1,2,3,6,4,5,4};
        OptionalInt max= Arrays.stream(arr).max();
        System.out.println(max);
        Integer[] arr1={1,2,5,4,7,8,9,88,45,};

        Optional<Integer>max1= Arrays.stream(arr1).max(Integer::compareTo);
        OptionalInt value= Arrays.stream(arr1).mapToInt(Integer::intValue).max();
        Arrays.stream(arr1);
        IntStream.of(arr).max();
        System.out.println(max1.get());

    }
}
