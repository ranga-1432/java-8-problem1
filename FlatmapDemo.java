package in.java8.Streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class User{
	private String name;
	private String phone;
	private List<String> email;
	public User(String name, String phone, List<String> email) {
		super();
		this.name = name;
		this.phone = phone;
		this.email = email;
	}
	public String getName() {
		return name;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public List<String> getEmail() {
		return email;
	}
	public void setEmail(List<String> email) {
		this.email = email;
	}
	public void setName(String name) {
		this.name = name;
	}
}
public class FlatmapDemo {
	public static void main(String[] args) {
		List<User> u =Stream.of(new User("karthik","1234",Arrays.asList("k@gmail.com","k1@gmail.com")),
				new User("divya","12345",Arrays.asList("d@gmail.com","d1@gmail.com"))).collect(Collectors.toList());
		List<String> pno= u.stream().map(User::getPhone).collect(Collectors.toList());
		System.out.println(pno);
		List<List<String>> em =u.stream().map(User::getEmail).collect(Collectors.toList());
		
	}


}
