package in.java8.Streamapi;

import java.util.Arrays;
import java.util.List;

public class Demo5 {
	public static void main(String[] args) {
		List<String> names=Arrays.asList("Kiran","kartheek","arun");
		names.stream().map(k->k.toUpperCase()).forEach(System.out::println);
		System.out.println("-----------------------------");
		
		names.stream().mapToInt(k->k.length()).forEach(System.out::println);
		System.out.println("------------------------------");
		
		names.stream().filter(n->n.startsWith("a")).map(k->k.toUpperCase()).forEach(System.out::println);
	}

}
