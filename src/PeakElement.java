import java.util.ArrayList;
import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;

public class PeakElement {
    public void peakElement(){
        int[] ar={1,2,3,6,5,4};
        int[] res= Arrays.stream(ar).filter(n->n>3).peek(System.out::print).toArray();

        Arrays.stream(ar).skip(1).peek(System.out::println).toArray();
        Arrays.stream(ar).limit(2).peek(System.out::print).toArray();

        IntSummaryStatistics summery=Arrays.stream(ar).summaryStatistics();
        System.out.println(summery);

        List<Integer> a1=new ArrayList<>(Arrays.asList(1,2,3,6,5,4,7,8));
        IntSummaryStatistics statistics=a1.stream().mapToInt(Integer::valueOf).summaryStatistics();
        System.out.println(statistics.getAverage());

    }
}
