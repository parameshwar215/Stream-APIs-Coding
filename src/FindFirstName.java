import java.sql.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FindFirstName {

    public void findFirstName(){
        List<String> ar=new ArrayList<>(Arrays.asList("P paramesh","V Eshwar","R Vittal"));
        List<String> res=ar.stream().map(name->name.split(" ")[1]).toList();
        System.out.println(res);
    }

}
