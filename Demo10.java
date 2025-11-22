package in.java8.Streamapi;

import java.util.Arrays;
import java.util.List;

class Book{
	String authorName;
	String country;
	public Book(String authorName, String country) {
		super();
		this.authorName = authorName;
		this.country = country;
	}
	
}

public class Demo10 {
	public static void main(String[] args) {
		Book b1= new Book("Karthik","India");
		Book b2= new Book("machi","aus");
		Book b3= new Book("srujan","uk");
		Book b4= new Book("jaggu","us");
		List<Book> list=Arrays.asList(b1,b2,b3,b4);
		boolean b5=list.stream().anyMatch(k->k.country.equals("India"));
		System.out.println(b5);
		boolean b6=list.stream().allMatch(k->k.country.equals("uk"));
		System.out.println(b6);
		//boolean b7=list.stream().no
	}

}
