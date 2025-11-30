import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FlatMaps {
    public void implementFlatMaps(){
        List<List<Integer>> ar=Arrays.asList(Arrays.asList(1,2,3,7),Arrays.asList(99,88,77,55));
        List<Integer> ar1=ar.stream().flatMap(List::stream).filter(n->n>2).toList();
       System.out.println(ar);
       System.out.println(ar1);

       List<String> list=new ArrayList<>(Arrays.asList("parameshwar","Eshwar"));
       System.out.println(list);
       List<Character> charList=list.stream().flatMap(str->str.chars().mapToObj(c->(char)c)).distinct().toList();
       System.out.println(charList);
    }
}
