package collection;
import java.util.ArrayList;
public class ArraysListDemo {  
	 public static void main(String[] args) {
		 ArrayList<Integer>  as = new ArrayList<>();
		 as.add(1);
		 as.add(2);
		 as.add(3);
		 System.out.println(as);
		 as.add(0,20);
		 System.out.println(as);
		 as.set(0, 10);
		 System.out.println(as);
		 
	 }
}
