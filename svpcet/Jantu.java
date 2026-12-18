package svpcet;

interface Jantu1 {
void sound();
void eat();
}
class Lion implements Jantu1{
	public void sound() {
		System.out.println("Lion roar");
		}
	public void eat() {
		System.out.println("Lion eats biryani");
	}
}
public class Jantu{
	public static void main(String[]args) {
		Lion d=new Lion();
		d.sound();
		d.eat();
	}
}
