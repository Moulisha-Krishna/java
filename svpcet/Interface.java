package svpcet;
interface Interface1 {
		double add();
		double sub();
		}
		class L implements Interface1{
			public double add(double a,double b) { 
				return a+b;
				}
			public double sub(double a,double b) {
				return a-b;
			}
			public double add() {
				return 0;
			}
			public double sub() {
				return 0;
			}
			
		public class Interface{
			public static void main(String[]args) {
				L z=new L();
				z.add();
				z.sub();
			}
		}
}
