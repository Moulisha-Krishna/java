package svpcet;

//public class Hierachy {
	class Animal{
		void run() {
			System.out.println("running");
		}
	}
	class Dog extends Animal{
		void stop() {
			System.out.println("stopped");
		}
	}
	class Cat extends Animal{
		void sing() {
			System.out.println("singing");
		}
	}
	public class Hierachy{
		public static void main(String[]args) {
			Dog d=new Dog();
			d.stop();
			d.run();
			Cat c=new Cat();
			c.sing();
		}
	}

	