package in.java8.Streamapi;

import java.util.stream.Stream;

//Print emp name with emp age 
//whose salary is >=10000 using streamapi
// 1.using filter.
// 2. using filter and map.

class Employee1{
	String name;
	int age;
	double salary;
	public Employee1(String name, int age, double salary) {
		//
		this.name = name;
		this.age = age;
		this.salary = salary;
	}
	
	
}
public class Demo6 {
	public static void main(String[] args) {
		Employee1 e1=new Employee1("karthik",36,10000.00);
		Employee1 e2=new Employee1("pinki ",36,19000.00);
		Employee1 e3=new Employee1("sahil",24,17000.00);
		Employee1 e4=new Employee1("jaggu",23,30000.00);
		Employee1 e5=new Employee1("srujan",21,18000.00);
		Stream<Employee1> s1 = Stream.of(e1,e2,e3,e4,e5);
		//s1.filter(k ->k.salary>10000.00).map(k ->k.name+"-"+k.age).forEach(System.out::println);
		
		System.out.println("--------------------");
		s1.filter(k->k.age>23).forEach(k->System.out.println(k.name+"--"+k.age+"--"+k.salary));
	}

}
