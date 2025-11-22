package in.java8.Streamapi;
//Group By is used to categorise the data / grouping the data

import java.io.ObjectInputStream.GetField;
//when we use grouping by ()
import java.util.ArrayList;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

class Employee{
  int id;
  String name;
  int age;
  String gender;
  String department;
  int yearofJoining;
  double salary;
  
  public Employee(int id, String name, int age, String gender, String department, int yearofJoining, double salary) {
    super();
    this.id = id;
    this.name = name;
    this.age = age;
    this.gender = gender;
    this.department = department;
    this.yearofJoining = yearofJoining;
    this.salary = salary;
  }
  public int getId() {
    return id;
  }
  public void setId(int id) {
    this.id = id;
  }
  public String getName() {
    return name;
  }
  public void setName(String name) {
    this.name = name;
  }
  public int getAge() {
    return age;
  }
  public void setAge(int age) {
    this.age = age;
  }
  public String getGender() {
    return gender;
  }
  public void setGender(String gender) {
    this.gender = gender;
  }
  public String getDepartment() {
    return department;
  }
  public void setDepartment(String department) {
    this.department = department;
  }
  public int getYearofJoining() {
    return yearofJoining;
  }
  public void setYearofJoining(int yearofJoining) {
    this.yearofJoining = yearofJoining;
  }
  public double getSalary() {
    return salary;
  }
  public void setSalary(double salary) {
    this.salary = salary;
  }
  
  
  @Override
  public String toString() {
    return "Employee [id=" + id + ", name=" + name + ", age=" + age + ", gender=" + gender + ", department="
        + department + ", yearofJoining=" + yearofJoining + ", salary=" + salary + "]";
  }
}
public class Demo11 {
	 /**
	 * @param args
	 */
	public static void main(String[] args) {
		    List<Employee> emplist = new ArrayList<>();
		    emplist.add(new Employee(10,"srujan",23,"male","Developer",2021,30000.0));
		    emplist.add(new Employee(11,"satish",23,"male","HR",2022,25000.0));
		    emplist.add(new Employee(12,"jaggu",23,"male","sales and marketing",2023,15000.0));
		    emplist.add(new Employee(13,"ranga",24,"male","product Developement",2024,25000.0));
		    emplist.add(new Employee(14,"pinkuu",29,"female","HR",2025,30000.0));
		    emplist.add(new Employee(15,"rakshith",19,"male","HR",2023,27000.0));
		    emplist.add(new Employee(16,"arman",23,"male","sales and marketing",2024,24000.0));
		    emplist.add(new Employee(17,"ruchitha",23,"female","product Developement",2025,33000.0));
		    
		    System.out.println(emplist);
		    //1. How many males and females in emp
		    
		    Map<String,Long> temp= emplist.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));
		    System.out.println(temp);
		    
		    
		    //2. print the name the name of the department
		    System.out.println("answer for second question");
		    System.out.println("-----------------------");
		    
		    emplist.stream().map(Employee::getDepartment).distinct().forEach(System.out::println);
		    System.out.println("answer for third question");
		    System.out.println("-----------------------");
		    //3. avg age of male and female employee
		    Map<String,Double> avg=emplist.stream().collect(Collectors.groupingBy(Employee::getGender,Collectors.averagingInt(Employee::getAge)));
		    System.out.println(avg);
		    
		    //4. Highest paid employee in org..
		    
		    System.out.println("answer for third question");
		    System.out.println("-----------------------");
		    Optional<Employee> hp =emplist.stream().collect(Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)));
		    System.out.println(hp.get().getName());
		    
		    //5. get the employee who joined  after 2015..
		    emplist.stream().filter(p->p.getYearofJoining()>2015).map(Employee::getName).forEach(System.out::println);
		    //6. count the number of employee in each department..
		    
		    Map<String,Long>ep=emplist.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.counting()));
		    System.out.println(ep);
		    //7.avg salary in each department..
		    Map<String,Double> avgsalary=emplist.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.averagingDouble(Employee::getSalary)));
		    System.out.println(avgsalary);
		    //8. Get the youngest emp of hr department male
		    //Map<String>
		    Optional<Employee>ya=emplist.stream().filter(p ->p.getDepartment()=="HR" && p.getGender()=="male").min(Comparator.comparing(Employee::getAge));
		    System.out.println(ya.get().getName());
		    // 9. who has most experience in organisation..
		    Optional<Employee> exp=emplist.stream().min(Comparator.comparing(Employee::getYearofJoining));
		    System.out.println(exp.get().getName());
		    System.out.println(exp.get().getId());
		    // 10. how many males and females in hr dept..
		    Map<String,Long>fm=emplist.stream().filter(m ->m.getDepartment()=="HR").collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));
		    System.out.println(fm);
		    System.out.println("-------------------------");
		    // 11. what is the average salary of male and female emp..
		    Map<String, Double>avgfm=emplist.stream().collect(Collectors.groupingBy(Employee::getGender,Collectors.averagingDouble(Employee::getSalary)));
		    System.out.println(avgfm);
		    System.out.println("12th_____________");
		    //12. list of all employee in each dept
		    Map<String ,List<Employee>> ed= emplist.stream().collect(Collectors.groupingBy(Employee::getDepartment));
		    System.out.println(ed);
		    // 13. avg sal and total sal of whole org
		    DoubleSummaryStatistics d=emplist.stream().collect(Collectors.summarizingDouble(Employee::getSalary));
		    //processes the stream and calculates 
		    //Statistics based on the salary
		    System.out.println("Count = "+d.getCount());
		    System.out.println("Sum= "+d.getSum());
		    System.out.println("Average= "+d.getAverage());
		    System.out.println("max= "+d.getMax());
		    System.out.println("min= "+d.getMin());
		    //13. dept woth highest number of employee
		    Map<String ,Long> dc= emplist.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
		    Optional<Map.Entry<String , Long>> maxdept= dc.entrySet().stream().max(Map.Entry.comparingByValue());	
		    // returns an optional interface 
		    if(maxdept.isPresent()) {
		    	System.out.println("Dept: "+maxdept.get().getKey()+"-"+maxdept.get().getValue()+"Employees");
		    	
		    }
		    else {
		    	System.out.println("No departments found");
		    }
		    System.out.println("--------------------");
		    emplist.stream()
		    .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting())).
		    entrySet()// Map<String ,Long> into 
		              //
		    .stream()
		    .max(Map.Entry.comparingByValue())
		    // Returns -an Optional <Map.Entry<String,Long>>
		    // find the max value
		    .ifPresent(e1 ->System.out.println("Department name and employees count: "+e1.getKey()+" : dept"+e1.getValue()+"- Employees"));
		    
		    // 15. Second Highest salary of emp..
		    Double sh = emplist.stream().map(Employee::getSalary).distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(0.0);
		    System.out.println(sh);
		  }
}
