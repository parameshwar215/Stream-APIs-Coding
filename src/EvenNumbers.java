import java.lang.reflect.Array;
import java.util.Arrays;

public class EvenNumbers {
    public void printEvenNumber(){
        int[] arr={1,2,3,4,5,6,7,8};
        Arrays.stream(arr).filter(ele->ele%2==0).forEach(System.out::println);

        int[] a1=Arrays.stream(arr).map(ele->ele*2).toArray();
        System.out.println(Arrays.toString(a1));

    }
}
