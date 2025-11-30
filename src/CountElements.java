import java.util.Arrays;

public class CountElements {
    public void countElement(){
        int[] arr={7,8,5,4,1,2,3,10,4};
        long count= Arrays.stream(arr).filter(ele->ele>5).count();
        System.out.println(count);

    }
}
