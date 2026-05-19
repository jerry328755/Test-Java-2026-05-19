package testdemo2;

import java.util.HashMap;
import java.util.Map;

public class TestMain2 {
    public static void main(String[] args) {
        HashMap<String, Integer> hm = new HashMap<>();
        hm.put("张三", 85);
        hm.put("李四", 92);
        hm.put("王五", 78);
        hm.put("赵六", 90);
        hm.put("王五", 82);
        hm.remove("赵六");
        for (Map.Entry<String, Integer> entry : hm.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
        System.out.println("___________________");
        System.out.println("集合大小:"+hm.size());
        System.out.println("________________");
        if(hm.containsKey("张三")){
            System.out.println("true");
        }else{
            System.out.println("false");
        }
        if(hm.containsKey("赵六")){
            System.out.println("true");
        }else{
            System.out.println("false");
        }
    }
}
