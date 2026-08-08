package JCM.ArrayList;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class prog1 {
    public static void main(String[] args) {
        //List or collection ->interface

        //ArrayList ->concerte class
        ArrayList<Integer> list=new ArrayList<>();  
        list.add(10);
        list.add(20);
        list.add(30);
        System.out.println(list);
        list.add(40);
        System.out.println(list);

        //remove
        list.remove(0);
        System.out.println(list);

        //list 2
        ArrayList<Integer> list2= new ArrayList<>();
        list2.add(35);
        list2.add(46);
        list2.add(69);

        list.addAll(list2);
        System.out.println(list);
        list.removeAll(list2);
        System.out.println(list);
        System.out.println(list.size());

        System.out.println("printing list 2 : "+ list2);
        list2.clear();
        System.out.println(list2.size());
        //Iterator :Its is standard way of traversing from one element to another 

        //I want to traverse list using iterator
        // Iterator ->hasNext()->if element is present present element ke agge then it prints "true"  ->>move to next element also ,  else "False"

        Iterator<Integer> iterator=list.iterator();
        while (iterator.hasNext()){
            System.out.println("Element : "+iterator.next());
        }

        ArrayList<Integer>list3=new ArrayList<>();
        list3.add(34);
        list3.add(36);
        list3.add(37);
        System.out.println(list3.get(1));
        System.out.println("before setting :" +list3);
        list3.set(1,1000);
        System.out.println("after setting the element : "+ list3);

        //toArray
        // Object[] arr=list3.toArray();
        // for (Object obj : arr) {
        //     System.out.println(obj);
        // }
        //contains
        // System.out.println(list3.contains(36));
        // System.out.println(list3.contains(34));
        //sort
        Collections.sort(list3);
        System.out.println(list3);

        // List<Integer> list =new ArrayList<>();
        // Collection<Integer> collection=new ArrayList<>();

    }
}
