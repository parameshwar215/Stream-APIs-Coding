import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//record Student(int id,String name,int age){
//
//}
class Student{
    int id;
    String name;
    int age;

    Student(int id,String name,int age){
        this.id=id;
        this.age=age;
        this.name=name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}


public class GroupingBy {

    public void groupingBy(){
        Student s1=new Student(1,"Param",22);
        Student s2=new Student(2,"Eshwar",27);
        Student s3=new Student(3,"Vittal",25);
        Student s4=new Student(4,"Lucky",22);
        Student s5=new Student(5,"Neeraj",22);
        Student s6=new Student(6,"Jack",27);
        Student s7=new Student(7,"Sparrow",22);
        List<Student> students=new ArrayList<>();
        students.add(s1);
        students.add(s2);
        students.add(s3);
        students.add(s4);
        students.add(s5);
        students.add(s6);
        students.add(s7);
        Map<Integer,List<Student>> groupedByAge=students.stream().collect(Collectors.groupingBy(Student::getAge));
        System.out.println(groupedByAge);


    }
}
