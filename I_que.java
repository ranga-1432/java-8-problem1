package in.java8.Streamapi;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/*
 * 1. Display product name and cost where cost is >27k
 * using filter and map
 * 2. Display product name where cost = 30k.
 * 3. Total cost of all products.
 * 4. Display max and min cost of the product
 * 5. Convert from list to set.
 * 6. convert from list to map
 */
class product{
	private int id;
	private String Product;
	private double cost;
	public product(int id, String product, double cost) {
		super();
		this.id = id;
		Product = product;
		this.cost = cost;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getProduct() {
		return Product;
	}
	public void setProduct(String product) {
		Product = product;
	}
	public double getCost() {
		return cost;
	}
	public void setCost(double cost) {
		this.cost = cost;
	}
}
public class I_que {
	public static void main(String[] args) {
		List<product> list = new ArrayList<>();
	    list.add(new product(1, "Java",28500.5));
	    list.add(new product(2, "Python",27500.5));
	    list.add(new product(3, "MERN",26500.5));
	    list.add(new product(4, "Testing",25500.5));
	    list.add(new product(5, "MEAN",30000.0));
	    
	    List <String> list1 = list.stream().filter(p->p.getCost()>27000).map(k->k.getCost()+" "+k.getProduct()).collect(Collectors.toList());
	    list1.forEach(System.out::println);
	    System.out.println("...............");
	    
	    list.stream().filter(product->product.getCost()==30000).forEach(product->System.out.println(product.getProduct()));
	    System.out.println("...............");
	    
	    System.out.println("Total cost="+list.stream().collect(Collectors.summingDouble(product -> product.getCost())));
	    System.out.println("................");
	    
	    System.out.println(list.stream().collect(Collectors.summingDouble(product :: getCost)));
	    System.out.println("................");
	    
	    System.out.println("Max cost = "+list.stream().max(Comparator.comparingDouble(product::getCost)));
	    System.out.println("................");
	    System.out.println("Max cost = "+list.stream().max(Comparator.comparingDouble(product::getCost)).get());
	    System.out.println("................");
	    System.out.println("Min cost = "+list.stream().min(Comparator.comparingDouble(product::getCost)).get().getProduct());
	    System.out.println("................");
	    System.out.println("List to Set "+list.stream().filter(product->product.getCost()<30000).map(product::getCost).collect(Collectors.toSet()));
	    System.out.println("..................");
	    System.out.println("List"+list.stream().filter(product->product.getCost()<30000).map(product::getCost).collect(Collectors.toList()));
	    System.out.println("..................");
	    
	    System.out.println(list.stream().collect(Collectors.toMap(product::getId,product::getProduct)));
	    
	    // or
	    
	    Map < Integer, String > map = list.stream().collect(Collectors.toMap(p->p.getId(),p->p.getProduct()));
	    System.out.println(map);
	}

}
