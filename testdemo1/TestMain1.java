import java.util.HashSet;

public class TestMain1 {
    public static void main(String[] args) {
        HashSet<Employee> hs=new HashSet<>();
        Employee e1=new Employee("E001", "张三");
        Employee e2=new Employee("E002", "李四");
        Employee e3=new Employee("E001", "张二");
        Employee e4=new Employee("E003", "王五");
        hs.add(e1);
        hs.add(e2);
        hs.add(e3);
        hs.add(e4);
        System.out.println("集合大小:"+hs.size());
        for (Employee a:hs) {
           System.out.println(a); 
        }
        System.out.println("___________________");
        if(hs.contains(new Employee("E002", ""))){
            System.out.println("true");
        }else{
            System.out.println("false");
        }
    }
}
