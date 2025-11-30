import java.util.Arrays;
import java.util.OptionalInt;

public class FindAny {

    public void findAny(){
        int[] ar={1,2,3,6,5,4,7,8};
        OptionalInt res=Arrays.stream(ar).findFirst();
        System.out.println(res);
    }
}
