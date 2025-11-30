import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class ReduceToSum {

    public void reduceToSum(){
        int[] arr={5,5,5,6,4,6,24};
        int res= Arrays.stream(arr).filter(ele->ele>5).reduce(0,Integer::sum);
      //  int res= Arrays.stream(arr).reduce(0,Integer::divideUnsigned);
        System.out.println(res);




    }
}
