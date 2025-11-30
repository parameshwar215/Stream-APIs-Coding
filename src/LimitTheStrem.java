import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LimitTheStrem {

    public void limitTheStrem(){

        List<Integer> arr=new ArrayList<>(Arrays.asList(1,2,3,4,5,6));
        List<Integer> res=arr.stream().limit(8).toList();
        int  res1=arr.stream().limit(2).mapToInt(Integer::intValue).sum();
        System.out.println(res1);
        System.out.println(res);

    }

}
