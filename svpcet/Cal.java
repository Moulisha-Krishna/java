package svpcet;//compiletime 

public class Cal {
 void add(int a) {
	System.out.println(a);
}
 void add(double a,double b) {
	 System.out.println(a+b);
 }
 void  add(float a,float b,float c) {
	 System.out.println(a+b+c);
 }
 public static void main(String[]args) {
	 Cal a=new Cal();
	 a.add(10);
	 a.add(1.35,2.76);
	 a.add(2.4,3.5);
 }
}
