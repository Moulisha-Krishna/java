package svpcet;
 class Birds1 {
void sound() {
	System.out.println("birds are singing");
}
}
class Duck extends Birds1{
	void sound() {
		System.out.println("quc");
	}
}
	class Hen extends Birds1{
		void sound() {
			System.out.println("cucu");
		}
	}
		public class Birds{
		public static void main(String[]args) {
			 Birds1 b;
			 b=new Duck();
			 b.sound();
			 b=new Hen();
			 b.sound();
		}
	}

	
	

