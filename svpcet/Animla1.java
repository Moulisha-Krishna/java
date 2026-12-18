package svpcet;//abstract

abstract class Animal2 {
		abstract void sound();
		void eat() {
		System.out.println("animal is eating");
		}
}
		class Pig extends Animal2{
			void sound() {
				System.out.println("pig uff");	
		}
		}
		class Rat extends Animal2{
			@Override
			void sound() {
				System.out.println("rat chwe");
			}
		}
		public class Animla1{
			public static void main(String[]args) {
		Pig a=new Pig();
		a.sound();
			Rat c=new Rat();
			c.sound();
		}	
}

