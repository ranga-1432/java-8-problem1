package in.java8.Streamapi;

import java.util.stream.Stream;

// Display name and age (age id >15, name start with k)
//using stream api and lamda expression

class User{
	String name;
	int age;
	public User(String name,int age) {
		this.name=name;
		this.age=age;
	}
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "User [name="+name+", age="+age+"]";
	}
}
public class Demo4 {
	public static void main(String[] args) {
		User u1 =new User("kiran",16);
		User u2 =new User("srujan",17);
		User u3 =new User("pinki",12);
		User u4 =new User("monkey",10);
		User u5 =new User("kartheek",20);
		Stream<User> stream=Stream.of(u1,u2,u3,u4,u5);
		stream.filter(k->k.age >15 && k.name.startsWith("k")).forEach(System.out::println);
		
	}

}
