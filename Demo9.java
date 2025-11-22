package in.java8.Streamapi;

import java.util.Arrays;
import java.util.List;

public class Demo9 {
	public static void main(String[] args) {
		List<String> lang=Arrays.asList("c","java","python","scala");
		lang.stream().limit(2).forEach(System.out::println);
		System.out.println("---------------------------");
		lang.stream().skip(2).forEach(System.out::println);
		System.out.println("----------------------------");
		List<String> names=Arrays.asList("kiran","srujan","jaggu","machi");
		names.stream().distinct().forEach(System.out::println);

	}

}
