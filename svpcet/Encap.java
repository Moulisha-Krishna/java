package svpcet;

 class Encap1 {
private String name;
private int age;
Encap1(String name,int age){
	this.name=name;
	this.age=age;
}
String getName() {
return name;
}
int getAge() {
	return age;
}
}
public class Encap{
	public static void main(String []args) {
		Encap1 s=new Encap1("chandan",29);
		String f=s.getName();
		int a=s.getAge();
		System.out.println(f);
		System.out.println(a);
	}
}

