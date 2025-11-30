import java.util.Arrays;
import java.util.stream.IntStream;

public class IntStreamImplementation {

    public void intStreamImplementation(){

       int[] arr= IntStream.iterate(0,n->n+2).limit(10).toArray();
       System.out.println(Arrays.toString(arr));

       int[]  ar1=IntStream.range(1,5).toArray();
       IntStream.of(ar1).filter(n->n>2).peek(System.out::print).count();
       int[] ar2=IntStream.rangeClosed(1,5).toArray();
       System.out.println("Range is Exclusive:"+Arrays.toString(ar1));
       System.out.println("Range is Inclusive:"+Arrays.toString(ar2));

    }
}
