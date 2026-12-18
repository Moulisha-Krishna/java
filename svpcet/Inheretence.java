package svpcet;

public class Inheretence {
	 class A {
	void run() {
		System.out.println("running");
	}
	}
	class B extends A{
		void run() {
			System.out.println("dog is running");
		}
		void stop() {
			System.out.println("stopped");
		}
	}
	public class Demo{
		public static void main(String[]args) {
		/*	B b=new B();
			b.run();
			b.stop();*/
		}
	}

}
