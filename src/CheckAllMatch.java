import java.util.Arrays;

public class CheckAllMatch {
    public void chrckAllMatch(){
        int[] ar={1,2,5,4,6};
        boolean res= Arrays.stream(ar).allMatch(n->n>0);
        System.out.println("match all:"+res);


        boolean result=Arrays.stream(ar).noneMatch(n->n>0);
        System.out.println("Non match"+result);
    }
}
