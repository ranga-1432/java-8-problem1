package in.java8.Streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

/*
 * what is a flatMap(Function f) method?
 * it is used to flaten list of streams into single stream.
 * it is used to convert the 2 stream lists into a one stream
 * the below program is syntax purpose only
 */

public class Demo8 {
	public static void main(String[] args) {
		List<String> languages=Arrays.asList("c#","Java","python","scala");
		List<String> ftech=Arrays.asList("html","css","js","reactjs");
		
		
		
		List<List<String>> devoloper=Arrays.asList(languages,ftech);
		
		devoloper.stream().forEach(System.out::println);
		
		System.out.println("-------------------");
		//before flat map
		
		Stream<String> s1=devoloper.stream().flatMap(l->l.stream());
		s1.forEach(System.out::println);
		// after flat map
		
	}

}
