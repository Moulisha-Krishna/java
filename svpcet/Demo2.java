package svpcet;//method overloding

public class Demo2 {
static void dog() {
}
static void dog(int a,int b) {
	System.out.println("hello");
}
static void dog(int d,float c) {
	System.out.println("hi");
}
public static void main(String[]args) {
	dog();
	dog(10,20);
	dog(10,20f);
}
}
