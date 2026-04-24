import java.util.HashMap;
public class HashMaps {
    public void main(String[] args){
        HashMap<String,Integer> map = new HashMap();
        map.put("apple",1);
        map.put("orange",2);
        System.out.println(map);
        map.put("orange",1000);
        System.out.println(map);
        map.put("coconut",5);
        map.remove("coconut");
        System.out.println(map.containsKey("coconut"));
        System.out.println(map.containsValue(1));
        System.out.println(map.get("coconut"));
        for (String key : map.keySet()){
            System.out.println(key + ": $"+map.get(key));
        }
    }
}
