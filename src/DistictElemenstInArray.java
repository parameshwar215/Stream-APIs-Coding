import java.util.*;

public class DistictElemenstInArray {
    public void findDistictElements(){
        int[] ar={1,1,2,2,3,3,4,5,4,6,9,8,7};
        System.out.println(Arrays.toString(ar));

        int[] res= Arrays.stream(ar).distinct().toArray();
        System.out.println(Arrays.toString(res));

        List<Integer> ar2= new ArrayList<>(Arrays.asList(1,12,3,6,5,4,44,11,22,55,66,55,7));
        List<Integer> res1=ar2.stream().distinct().toList();
        System.out.println(res1);

        // Map<Integer,Integer> map=new HashMap<>();
         Map<Integer,Integer> map=new LinkedHashMap<>();
         for(int ele:ar2){
             map.put(ele,map.getOrDefault(ele,0)+1);
         }
        System.out.println(map);

    }
}
