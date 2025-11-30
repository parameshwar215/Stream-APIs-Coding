import java.lang.reflect.Array;
import java.util.*;
import java.util.stream.Collectors;

public class DistinctElements {
    public void findTheDistinctElements(){
        int[] ar={1,2,3,1,2,4,5,2,4};
        int[] distinct= Arrays.stream(ar).
                distinct().
                toArray();
        System.out.println(Arrays.toString(distinct));

        String str="Parameshear";
        char[] arr=str.toCharArray();
        List<Character> distinctChars=str.chars().mapToObj(c->(char)c).distinct().sorted().toList();
        System.out.println(distinctChars);

        String name="Parameshwa Reddy Pothunagari";
        List<Character> distChar=name.chars().mapToObj(c->(char)c).filter(c->c!=' ').distinct().toList();
        System.out.println(distChar);

        String[] a={"parameshwar","pothuanagri","reddy"};
        List<Character> a1= Arrays.stream(a).flatMap(string->string.chars().mapToObj(c->(char)c)).toList();
        System.out.println(a1.stream().distinct().toList());







        List<String> a2=new ArrayList<>(Arrays.asList("Parameshwar","parameshwar","Eshwar","Vittal"));

        System.out.println(a2);
        List<String> ar2=a2.stream().map(e->e.toLowerCase()).distinct().toList();
        System.out.println("Distict words:"+ar2);
        List<Character> a3=a2.stream().flatMap(names->names.chars().mapToObj(c->(char)c)).distinct().toList();
        System.out.println(a3);

        Map<String, Long> frequency1 = a2.stream()
                .collect(Collectors.groupingBy(s -> s, Collectors.counting()));

        System.out.println(frequency1);

        Map<String, Integer> frequency=new LinkedHashMap<>();
        for(String s:a2){
            frequency.put(s.toLowerCase(),frequency.getOrDefault(s.toLowerCase(),0)+1);
        }
        System.out.println(frequency);

        String s="Parameshwar";
        String distict=s.chars()
                .distinct()
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.joining());
//        String sr=s.chars().mapToObj(c->(char)c).distinct().collect(Collectors.joining());
//        System.out.println(sr);\\

        System.out.println(distict);


    }

}
