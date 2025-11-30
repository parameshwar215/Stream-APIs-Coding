import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FindSum {
    public void findSum(){
        int[] arr={1,2,3,6,5,4};
        int res= Arrays.stream(arr).sum();
        System.out.println(res);

        List<Integer> a1=new ArrayList<>(Arrays.asList(1,4,5,8,9,7,6));
        int res1=a1.stream().mapToInt(Integer::valueOf).sum();
        System.out.println(res1);
        a1.stream().mapToInt(Integer::intValue).sum();
    }

}
