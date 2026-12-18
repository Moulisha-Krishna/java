/*package svpcet;//no input,no output;

public class Demo1 {
static void display() {
	System.out.println("welcome methods");
	
}
public static void main(String[]args) {
	display();
}
}*/
/*package svpcet;//input,no output;

public class Demo1 {
static void display(int a,int b) {
	int sum=a+b;
	System.out.println(sum);
}
public static void main(String[]args) {
	display(10,20);
}
}*/
/*package svpcet;//input,output

public class Demo1 {
static int display(int a,int b) {
	int sum=a+b;
	return sum;
}
public static void main(String[]args) {
	int f=display(10,20);
	System.out.println(f);
}
}*/
package svpcet;//no input,output

public class Demo1 {
static int display() {
	int a=10;
	int b=20;
	int sum=a+b;
	return sum;
}
public static void main(String[]args) {
	int f=display();
	System.out.println(f);
}
}
