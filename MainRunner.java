package StreamAPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MainRunner {
	public static void main(String[] args) {
		List<Integer> values = Arrays.asList(98,23,84,78,45,56);
		
		values.stream().sorted().forEach(System.out::println);//ascending order sorting
		
		System.out.println("---------------------------");
		
		values.stream()
		.sorted((x,y)->-x.compareTo(y))
		.forEach(System.out::println);//descending order sorting
	
		System.out.println("---------------------------");
		
		values.stream()
		.sorted(Comparator.reverseOrder())
		.forEach(System.out::println);//descending order sorting
		
		System.out.println("---------------------------");

		List<String> values1 = Arrays.asList("rama","sita","ravana");
		
		values1.stream()
		.sorted((s1,s2)->-Integer.compare(s1.length(), s2.length()))
		.forEach(System.out::println); //descending order sorting
		
		System.out.println("---------------------------");

		values1.stream()
		.sorted((s1,s2)->Integer.compare(s1.length(), s2.length()))
		.forEach(System.out::println); //ascending order sorting
		
		System.out.println("---------------------------");
		
		Map<Integer, String> idname = new HashMap<Integer, String>();
		idname.put(123, "ramesh");
		idname.put(129, "rajesh");
		idname.put(125, "rakesh");
		idname.put(126, "rupesh");
		idname.put(127, "girish");
		
		idname.forEach((k,v)->System.out.println(k+" "+v));
		
		System.out.println("---------------------------");

		idname.entrySet().stream()
		.sorted(Map.Entry.comparingByKey())
		//.sorted(Map.Entry.comparingByValue())
		.forEach(System.out::println);
		
		System.out.println("---------------------------");

		List<Integer> values2 = Arrays.asList(23,45,65,12);
		values2.stream()
		.map(x->x*2)
		.forEach(System.out::println);
		
		System.out.println("---------------------------");

		List<Integer> dvalues = values2.stream()
								.map(x->x*2)
								.collect(Collectors.toList());
		System.out.println(dvalues);
		
		System.out.println("---------------------------");

		List<Integer> values3 = Arrays.asList(23,46,54,65,87,76,27,98);
		List<Integer> evens = values3.stream().filter(x->x%2==0).toList();
		List<Integer> odds = values3.stream().filter(x->x%2==1).toList();
		System.out.println("Even num: "+evens);
		System.out.println("Odd num: "+odds);

		System.out.println("---------------------------");

		ArrayList<String> names = new ArrayList<>();
		names.add("ramesh");
		names.add("sita");
		names.add("rakesh");
		names.add("suresh");
		names.add("harish");
		names.add("tarun");

		long rcount = names.stream()
				.filter(s->s.startsWith("r"))
				.count();
		System.out.println("num of words strat with r:"+rcount);
		
		System.out.println("---------------------------");

		List<String> unames = names.stream()
				.map(String::toUpperCase)
				.toList();
		System.out.println(unames);
		
		System.out.println("---------------------------");

		boolean rs = names.stream()
				.anyMatch(s->s.startsWith("T")||s.startsWith("t"));
		System.out.println(rs); //true
		
		System.out.println("---------------------------");

		boolean rs1 = names.stream()
				.anyMatch(s->s.startsWith("T"));
		System.out.println(rs1); //false
		
		System.out.println("---------------------------");

		boolean rs2 = names.stream()
				.anyMatch(s->s.length()>=4);
		System.out.println(rs2); //true
		
		System.out.println("---------------------------");

		boolean rs3 = names.stream()
				.anyMatch(s->s.length()==4);
		System.out.println(rs3); //true
		
		System.out.println("---------------------------");

		List<Integer> values4 = List.of(23,45,67,45,44,88,23,65,43);
		List<Integer> oddvalues = values4.stream()
								.filter(x->x%2==1)
								.distinct()
								.toList();
		System.out.println(oddvalues);
		
		System.out.println("---------------------------");

		List<Integer> values5 = List.of(23,45,67,45,44,88,23,65,43);
		List<Integer> evenvalues = values4.stream()
								.filter(x->x%2==0)
								.distinct()
								.toList();
		System.out.println(evenvalues);
		
		System.out.println("---------------------------");

		List<Integer> values6 = List.of(2,6,8,5,4,6,9,2);
		int sum = values6.stream()
				.reduce(0, (a,b)->a+b);
		System.out.println(sum);
		
		System.out.println("---------------------------");

		int prod = values6.stream()
				.reduce(1, (a,b)->a*b);
		System.out.println(prod);
		
		System.out.println("---------------------------");

		List<String> names1 = List.of("rama","shama","bama");
		String line = names1.stream()
					.reduce(" ", (a,b)->a+b+" ");
		System.out.println(line);
	}
}
