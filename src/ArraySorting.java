import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArraySorting {


    public void sortAnArray(){

    int[] ar = {2, 1, 4, 6, 5, 7, 9, 8};
    int[] res= Arrays.stream(ar).sorted().toArray();
    System.out.println(Arrays.toString(res));

    List<Integer> ar1=new ArrayList<>(Arrays.asList(1,2,4,7,8,88,9,5,6));
    List<Integer>  res1=ar1.stream().sorted().toList();
    System.out.println(res1);
}

}
