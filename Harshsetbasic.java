
import java.util.HashSet;

public class Harshsetbasic {
    public static void main(String[] args) {
        // Set<Integer> set1=new HashSet<>();
        // Set<Integer> set2=new HashSet<>();
        // set1.add(1);
        // set1.add(2);
        // set1.add(3);
        // set1.add(4);
        // set2.add(3);
        // set2.add(4);
        // set2.add(5);
        // set2.add(6);
        // System.out.println(set1);
        // set1.retainAll(set2);//common
        // System.out.println(set1);
        // System.out.println(set2);
        // System.out.println(set2.containsAll(set2));

        // Set<Integer> set1=new LinkedHashSet<>();//it preserves the order , like jis order likhoge ushi mein preserve raheag, 
        // Set<Integer> set2=new LinkedHashSet<>();
        // set1.add(1);
        // set1.add(2);
        // set1.add(3);
        // set1.add(4);
        // set2.add(3);
        // set2.add(4);
        // set2.add(5);
        // set2.add(6);
        // System.out.println(set1);
        // set1.retainAll(set2);//common
        // System.out.println(set1);
        // System.out.println(set2);
        // System.out.println(set2.containsAll(set2));

        //HarhedSet ->0(1)
        //LinkedHarshSet ->0(n)
        //TreeSet ->BST ->o(log n)

        // Insertion ->add() addAll()
        // Acess: Iterator();
        // Removal:  remove(), removeAll();
        // Union:  addAll /Intersection ->retainAll()/Diffrence->removeAll()
        // Subset -  containAll()

        //Tree Set 

    //     Set<Integer> set1=new TreeSet<>();//it sort it print it 
    //     set1.add(40);
    //     set1.add(10);
    //     set1.add(10);
    //     set1.add(10);
    //     set1.add(20);
    //     set1.add(20);
    //     set1.add(30);
    //    System.out.println(set1);
        HashSet<Student>set=new HashSet<>();
        Student s1=new Student(1,"Babber");
        Student s2=new Student(2,"Tabber");
        Student s3=new Student(3,"Cabber");
        set.add(s1);
        set.add(s2);
        set.add(s3);
        System.out.println(set);


    }
}
