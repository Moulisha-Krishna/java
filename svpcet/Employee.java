package svpcet;

public class Employee {
String name;
int age;

Employee(String name,int age){
	this.name=name;
	this.age=age;
}

void display() {
	System.out.println(name);
	System.out.println(age);
}
public static void main(String[]args) {
	Employee a=new Employee("mouli",25);
	a.display();
	Employee a1=new Employee("devi",20);
	a1.display();
	
}
}
