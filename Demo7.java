package in.java8.Streamapi;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Demo7 {
	public static void main(String[] args) {
		List<Integer> numbers=List.of(5,10,25,60,6,8,13);
		// Fetc filtered elements into a list
		List<Integer> n=numbers.stream().filter(num ->num%2==0).collect(Collectors.toUnmodifiableList());
		// collect filtered elements into a list
		System.out.println(n);
		System.out.println("--------------------");
		//Stream.iterate(seed, unaryOperator)
		// seed- the starting value
		//(first element of the stream ).
		//unary operator -a function that ganerates the next element using the previous one.
		Stream.iterate(10, n1 ->n1+1).limit(5).forEach(System.out::println);
		
	}

}
