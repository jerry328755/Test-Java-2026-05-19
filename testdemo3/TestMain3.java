package testdemo3;

import java.util.HashMap;
import java.util.Map;

public class TestMain3 {
    public static void main(String[] args) {
        HashMap<Student,Integer> hm=new HashMap<>();
        Student s1=new Student("s001", "张三");
        Student s2=new Student("s002", "李四");
        Student s3=new Student("s001", "张小明");
        hm.put(s1, 85);
        hm.put(s2, 92);
        hm.put(s3, 90);
        System.out.println("打印当前map大小:"+hm.size());
        System.out.println("________________");
        Student s=new Student("s001", "随意");
        System.out.println(hm.get(s));
        System.out.println("____________________");
        for (Map.Entry<Student,Integer> entry:hm.entrySet()) {
            System.out.println(entry.getKey()+"->"+entry.getValue());
        }
        System.out.println("____________________");
        Student ss=new Student("s002", "suiyi");
        hm.remove(ss);
        System.out.println("打印当前map大小:"+hm.size());
    }
}
