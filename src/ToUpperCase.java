import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ToUpperCase {
    public void toUppercase(){
        List<String> a1=new ArrayList<>(Arrays.asList("Paramesh","Eshwar","Vittal"));
        System.out.println(a1);
       List<String> res=a1.stream().map(ele->ele.toUpperCase()).toList();
       // List<String> res=a1.stream().map(String::toUpperCase).toList();
        System.out.println(res);
    }


}
