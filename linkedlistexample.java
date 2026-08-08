
import java.util.Stack;


public class linkedlistexample {
    public static void main(String[] args) {
        //creation of string linked list 
        // LinkedList<String> linkedList=new LinkedList<>();
        //creation of integer linked list 
        // LinkedList<Integer> linkedlist=new LinkedList<>();
        // LinkedList<Integer> list=new LinkedList<>();  
        // list.add(10);
        // list.add(20);
        // list.add(30);
        // System.out.println(list);
        // list.add(40);
        // System.out.println(list);

        // //remove
        // list.remove(0);
        // System.out.println(list);

        // //list 2
        // LinkedList<Integer> list2= new LinkedList<>();
        // list2.add(35);
        // list2.add(46);
        // list2.add(69);

        // list.addAll(list2);
        // System.out.println(list);
        // list.removeAll(list2);
        // System.out.println(list);
        // System.out.println(list.size());

        // System.out.println("printing list 2 : "+ list2);
        // list2.clear();
        // System.out.println(list2.size());
       
        // list.add(30);
        // list.add(20);
        // list.add(30);
        // System.out.println("the original linked list "+list);

        // System.out.println(list.lastIndexOf(30));
        // // addfirst
        // list.addFirst(12);
        // // addlast
        // list.addLast(36);
        // System.out.println(list);
        // // list.getFirst()
        // // list.getLast()
        // // list.removeFirst()
        // // list.removeLast()
        // System.out.println(list.peek());
        // System.out.println(list.poll());
        // System.out.println(list);
        // list.offer(13);
        // System.out.println(list);

        // Stack
        Stack<Integer> stack=new Stack<>();
        stack.push(12);//push
        System.out.println(stack);
        stack.push(42);//push
        System.out.println(stack);
        stack.push(32);//push
        System.out.println(stack);
        stack.pop();
        System.out.println(stack);
        System.out.println(stack.peek());
        System.out.println(stack.search(12));
    
}
    
}
