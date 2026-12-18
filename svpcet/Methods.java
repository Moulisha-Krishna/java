package svpcet;
import java.util.*;
public class Methods {
public static void main(String[]args) {
	ArrayList<String> s=new ArrayList<>();//string is wrapper class
	s.add("mouli");
	s.add("vysu");
	System.out.println("students"+s);
	System.out.println(s.get(0));
	s.set(1, "ravi");
	System.out.println("student"+s);
	s.remove("priya");
	System.out.println("student"+s);
	System.out.println("size"+s.size());
	System.out.println("is chandan present"+s.contains("chandan"));
}
}
