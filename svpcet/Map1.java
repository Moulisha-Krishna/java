package svpcet;
import java.util.*;
public class Map1 {
		public static void main(String[]args) {
		Map<Integer,String> name=new HashMap<>();
			name.put(12,"dog");
			name.put(45,"cat");
			name.put(30,"eagle");
			System.out.println(name.get(12));
			System.out.println(name.containsKey(35));
			System.out.println(name.containsValue("cat"));
			System.out.println(name.size());
			//name.remove("eagle");
			System.out.println(name);
		}
		}


