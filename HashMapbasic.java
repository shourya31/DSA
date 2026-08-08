import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapbasic {
    public static void main(String[] args) {
        Map<String,String> set=new HashMap<>();
        //inseration
        set.put("in","india");
        // set.put("in","india2");(its handles error and exceptions on it's own)
        set.put("en","england");
        set.put("cn", "china");
        System.out.println(set);

        Map<String,String> table=new HashMap<>();
        table.put("br", "brazil");
        System.out.println("Before: "+table);
        table.putAll(set);
        System.out.println("After : "+table);

        //deletion
        table.remove("cn");
        System.out.println(table);
        
        // System.out.println(table.size());

        // table.putIfAbsent("en2", "england");
        // System.out.println(table);
        System.out.println(table.get("br"));
        // System.out.println(table.getOrDefault("kolkata", "None"));
        // System.out.println(table.containsKey("br"));
        //  System.out.println(table.containsValue("kolkata is beautiful place"));

        table.replace("br", "main pgagal hu");
        System.out.println(table);
        Set<String >keyset= table.keySet();//collection of key
        System.out.println(keyset);

        Collection<String>valueset=table.values();
        System.out.println(valueset);
    }
}
