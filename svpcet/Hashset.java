package svpcet;
import java.util.*;
public class Hashset {
public static void main(String[]args) {
	Set<String> name=new HashSet<>();
	name.add("dog");
	name.add("cat");
	name.add("eagle");
	System.out.println(name);
	System.out.println(name.contains("dog"));
	name.clear();
	System.out.println(name);
}
}
