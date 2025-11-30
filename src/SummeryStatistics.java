import java.util.ArrayList;
import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;

public class SummeryStatistics {

    public void findSummeryStatistics(){
        int [] ar={1,2,3,6,5,5,5,4};
        double rex= Arrays.stream(ar).mapToObj(ele->(Integer)ele).mapToInt(Integer::intValue).summaryStatistics().getAverage();
        double rex1= Arrays.stream(ar).summaryStatistics().getAverage();
        System.out.println("average value::"+rex);
        List<Integer> arr=new ArrayList<>(Arrays.asList(1,2,3,6,5));
        IntSummaryStatistics ress=arr.stream().mapToInt(Integer::intValue).summaryStatistics();
        System.out.println(ress);


        ress.getMin();
        System.out.println(ress.getMax());
    }
}
