package StreamAPI;

import java.util.*;
import java.util.stream.Collectors;

public class Employee {
	private String name;
	private int empid;
	private String dept;
	private int salary;
	
	public Employee(String name, int empid, String dept, int salary) {
		this.name = name;
		this.empid = empid;
		this.dept = dept;
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "(" + name + ", " + empid + "," + dept + "," + salary + ")";
	}

	public String getName() {
		return name;
	}

	public int getEmpid() {
		return empid;
	}

	public String getDept() {
		return dept;
	}

	public int getSalary() {
		return salary;
	}
	
}

class MainEMployee
{
	public static void main(String[] args) {
		List<Employee> employees = Arrays.asList(
				new Employee("Ravi", 25, "IT", 50000),
				new Employee("Anjali", 30, "HR", 45000),
				new Employee("Kiran", 28, "IT", 25000),
				new Employee("Divya", 35, "Finance", 75000),
				new Employee("Ajay", 32, "IT", 35000),
				new Employee("Pooja", 29, "HR", 48000)
				);
		employees.forEach(System.out::println);
		
		System.out.println("---------------------------------------------------------");
		
		//Print only emp names
		System.out.println("Only employee names: ");
		employees.stream()
				.map(Employee::getName)
				.forEach(System.out::println);
		
		System.out.println("---------------------------------------------------------");

		//collect all employee names in List
		System.out.println("All employee names in List: ");
		List<String> names = employees.stream()
										.map(Employee::getName)
										.toList();
		System.out.println(names);
		
		System.out.println("---------------------------------------------------------");
		
		System.out.println("Employee salary greater than 50000: ");
		employees.stream()
				.filter(e->e.getSalary()>50000)
				.forEach(System.out::println);
		
		System.out.println("---------------------------------------------------------");

		System.out.println("Arranged based on descending order: ");
		//Print employee details in descending order
		employees.stream()
				//.sorted((e1,e2)->e1.getSalary()>e2.getSalary() ? 1:-1)
				//.sorted(Comparator.comparingDouble(Employee::getSalary)) //Ascending Order
				.sorted(Comparator.comparingDouble(Employee::getSalary).reversed())  //Descending Order
				.forEach(System.out::println);
		
		System.out.println("---------------------------------------------------------");

		System.out.println("Employees in each dept: ");
		Map<String,List<Employee>> demp = employees.stream()
									.collect(Collectors.groupingBy(Employee::getDept));
		demp.forEach((k,v)->System.out.println(k+" "+v));
		
		System.out.println("---------------------------------------------------------");

		System.out.println("Employees in each dept: ");
		Map<String,List<Employee>> demp1 = employees.stream()
									.collect(Collectors.groupingBy(Employee::getDept));
		demp1.forEach((k,v)->{
							System.out.println(k+": ");
							v.forEach(System.out::println);
							});
		
		System.out.println("---------------------------------------------------------");

		System.out.println("Num of employees in each dept: ");
		Map<String, Long> deptCount = employees.stream()
										.collect(Collectors.groupingBy(Employee::getDept,Collectors.counting()));
		System.out.println(deptCount);
		
		System.out.println("---------------------------------------------------------");

		System.out.println("Num of employees in each dept: ");
		for (Map.Entry<String, Long> ep : deptCount.entrySet()) 
		{
		    System.out.println(ep.getKey() + " : " + ep.getValue());
		}
		//deptCount.forEach((k, v) -> System.out.println(k + " : " + v));

		System.out.println("---------------------------------------------------------");

		System.out.println("Employee names based on dept: ");
		Map<String, List<String>> empNames = employees.stream()
										.collect(Collectors.groupingBy(Employee::getDept,Collectors
												.mapping(Employee::getName, Collectors.toList())));
		empNames.forEach((k,v)->System.out.println(k+" : " +v));
											  
		System.out.println("---------------------------------------------------------");

		System.out.println("Employees in IT dept: ");
		employees.stream()
					.filter(e->e.getDept().equalsIgnoreCase("IT"))
					.map(Employee::getName)
					.forEach(System.out::println);
		
		System.out.println("---------------------------------------------------------");

		System.out.println("Department wise avg salary: ");
		Map<String, Double> deptavgsal = employees.stream()
											.collect(Collectors.groupingBy(Employee::getDept,
													Collectors.averagingDouble(Employee::getSalary)));
		deptavgsal.forEach((k,v)->System.out.println(k+" : "+v));
			
		System.out.println("---------------------------------------------------------");
		
		System.out.println("Highest salary: ");
		employees.stream()
				.max(Comparator.comparing(Employee::getSalary))
				.ifPresent(System.out::println);
		
		Employee he = employees.stream()
				.max(Comparator.comparing(Employee::getSalary))
				.get();
		System.out.println(he);
		
		System.out.println("---------------------------------------------------------");

		System.out.println("Lowest salary: ");
		Employee le = employees.stream()
				.min(Comparator.comparing(Employee::getSalary))
				.get();
		System.out.println(le);
		
		System.out.println("---------------------------------------------------------");

		
	}
}



















