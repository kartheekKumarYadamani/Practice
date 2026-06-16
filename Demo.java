import java.util.*;
import java.util.stream.Collectors;

public class Demo {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(10, 20, 15, 30, 25, 40, 50, 15, 20);

//        int result=numbers.stream().reduce(0,Integer::sum);
//        System.out.println(result);
//        Supplier<String> otpResult=()->{
//            String otp="";
//            for(int i=0;i<6;i++){
//                otp+=(int)(Math.random()*10);
//            }
//            return otp;
//        };

//        System.out.println(otpResult.get());

//        Sum of all numbers
       int sum= numbers.stream().mapToInt(Integer::intValue).sum();
       System.out.println(sum);

//       average of all numbers
        double avg=numbers.stream().mapToInt(Integer::intValue).average().orElse(0.0);
        System.out.println(avg);

//        maximum number
       int max= numbers.stream().max(Integer::compareTo).orElse(0);
        System.out.println(max);

//        minimum value
        int min=numbers.stream().sorted().findFirst().orElse(0);
        System.out.println(min);

//        count total elements
       int totalElements= numbers.size();
        System.out.println(totalElements);

//        even numbers
        List<Integer> evenNumber=numbers.stream().filter(i->i%2==0).toList();
        System.out.println(evenNumber);

//        odd numbers
        List<Integer> oddNumbers=numbers.stream().filter(i->i%2!=0).toList();
        System.out.println(oddNumbers);

//        Numbers > 25
        List<Integer> all25=numbers.stream().filter(i->i>25).toList();
        System.out.println(all25);

//        first number > 20
        int numberAbove20=numbers.stream().sorted().filter(i->i>20).findFirst().orElse(0);
        System.out.println(numberAbove20);

//        remove duplicates
        List<Integer> removeDuplicate=numbers.stream().distinct().toList();
        System.out.println(removeDuplicate);

//        ascending order
        List<Integer> sortedAsc=numbers.stream().sorted().toList();
        System.out.println(sortedAsc);

//       descending order
        List<Integer> sortedDesc=numbers.stream().sorted(Comparator.reverseOrder()).toList();
        System.out.println(sortedDesc);

//        second highest
       int secHigh= numbers.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(0);
        System.out.println(secHigh);

//        third highest
        int thirdHigh= numbers.stream().sorted(Comparator.reverseOrder()).skip(2).findFirst().orElse(0);
        System.out.println(thirdHigh);

//        second smallest
        int secSmall= numbers.stream().sorted().skip(1).findFirst().orElse(0);
        System.out.println(secSmall);

//        distinct numbers
       List<Integer> distinctNumbers= numbers.stream().distinct().toList();
        System.out.println(distinctNumbers);

//        count even numbers
        Long evenCount=numbers.stream().filter(i->i%2==0).count();
        System.out.println(evenCount);

//        count odd numbers
        Long oddCount=numbers.stream().filter(i->i%2!=0).count();
        System.out.println(oddCount);

//        square of all numbers
       List<Integer> squareNumbers= numbers.stream().map(i->i*i).toList();
        System.out.println(squareNumbers);

//        sum of squares
        int sumOfSquare=numbers.stream().map(i->i*i).mapToInt(Integer::intValue).sum();
        System.out.println(sumOfSquare);

//        frequency of each number
       Map<Integer,Long> frequency= numbers.stream().collect(Collectors.groupingBy(n->n, LinkedHashMap::new,Collectors.counting()));
        System.out.println(frequency);

//        duplicate numbers
        List<Integer> duplicates=frequency.entrySet().stream().filter(entry->entry.getValue()>1).map(Map.Entry::getKey).toList();
        System.out.println(duplicates);

//        unique numbers
        List<Integer> unique=frequency.entrySet().stream().filter(entry->entry.getValue()==1).map(Map.Entry::getKey).toList();
        System.out.println(unique);

//        partition even or odd
        Map<Boolean,List<Integer>> partitionNumbers=numbers.stream().collect(Collectors.partitioningBy(i->i%2==0));
        System.out.println(partitionNumbers);

//        group by odd ,even
       Map<String,List<Integer>> groupByEven= numbers.stream().collect(Collectors.groupingBy(i->i%2==0?"Even":"Odd"));
        System.out.println("Even : "+groupByEven.get("Even"));
        System.out.println("Odd : "+groupByEven.get("Odd"));

//        product of all numbers
        int product=numbers.stream().reduce(1,(num,prod)->num*prod);
        System.out.println(product);

//        largest even number
       int largestEven= numbers.stream().filter(i -> i % 2 == 0).max(Integer::compareTo).orElse(0);
        System.out.println(largestEven);

//       smallest odd number
       int smallOdd= numbers.stream().filter(i->i%2!=0).sorted().findFirst().orElse(0);
        System.out.println(smallOdd);

//        list to comma separated string
        String resultString=numbers.stream().map(String::valueOf).collect(Collectors.joining(","));
        System.out.println(resultString);

//        check all numbers are positive
       boolean isPositive= numbers.stream().allMatch(i->i>=0);
        System.out.println(isPositive);

        List<Employee> employees = Arrays.asList(
                new Employee( "Karthik",1, "IT", 50000),
                new Employee( "Ravi",2, "HR", 40000),
                new Employee( "Priya",3, "IT", 60000),
                new Employee( "Anu", 4,"Finance", 70000),
                new Employee( "Raj", 5,"HR", 45000),
                new Employee( "Sneha",6, "IT", 85000),
                new Employee( "Amit", 7,"Finance", 55000),
                new Employee( "Vikram",8, "Marketing", 48000)
        );

//        All employee names
       List<String> empNames= employees.stream().map(Employee::getName).toList();
        System.out.println(empNames);

//        All employee department names
        List<String> allDept=employees.stream().map(Employee::getDepartment).toList();
        System.out.println(allDept);

//        Employees count
        Integer empCount=employees.size();
        System.out.println(empCount);

//       highest sal emp
        Employee highSal= employees.stream().max(Comparator.comparing(Employee::getSalary)).orElse(null);
        System.out.println(highSal);

//        lowest sal emp
       Employee lowSal= employees.stream().min(Comparator.comparing(Employee::getSalary)).orElse(null);
        System.out.println(lowSal);

//        employee sal>50000
       List<Employee> salAbove50000= employees.stream().filter(emp->emp.getSalary()>50000).toList();
        System.out.println(salAbove50000);

//        employees from IT dept
        List<Employee> itEmp=employees.stream().filter(emp->emp.getDepartment().equalsIgnoreCase("IT")).toList();
        System.out.println(itEmp);

//        sort employees by sal
        List<Employee> sortBySal=employees.stream().sorted(Comparator.comparing(Employee::getSalary)).toList();
        System.out.println(sortBySal);

//        sort employees by name
        List<Employee> sortByName=employees.stream().sorted(Comparator.comparing(Employee::getName)).toList();
        System.out.println(sortByName);

//        count emp in IT dept
       Long itEmpCount= employees.stream().filter(emp->emp.getDepartment().equals("IT")).count();
        System.out.println(itEmpCount);

//        total sal expenditure
        double totalSal=employees.stream().mapToDouble(Employee::getSalary).sum();
        System.out.println(totalSal);

//        average salary
        double avgSal=employees.stream().mapToDouble(Employee::getSalary).average().orElse(0.0);
        System.out.println(avgSal);

//        second highest paid emp
        Employee secHighSalEmp=employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).skip(1).findFirst().orElse(null);
        System.out.println(secHighSalEmp);

//        top 3 paid emp
        List<Employee> top3Emp=employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).limit(3).toList();
        System.out.println(top3Emp);

//        emp with longest name
        Employee longestName=employees.stream().sorted(Comparator.comparing((Employee emp)->emp.getName().length()).reversed()).findFirst().orElse(null);
        System.out.println(longestName);

//       names in uppercase
       List<String> namesInUpper= employees.stream().map(emp->emp.getName().toUpperCase()).toList();
        System.out.println(namesInUpper);

//        names starts with "A"
       List<Employee> nameStartsWithA= employees.stream().filter(emp->emp.getName().startsWith("A")).toList();
        System.out.println(nameStartsWithA);

//        group emp by dept
        Map<String,List<Employee>> groupByDept=employees.stream().collect(Collectors.groupingBy(Employee::getDepartment));
        System.out.println(groupByDept);

//        count emp in each dept
        Map<String,Long> countByDept=employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.counting()));
        System.out.println(countByDept);

//        avg sal by dept
       Map<String,Double> avgSalByDept= employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.averagingDouble(Employee::getSalary)));
        System.out.println(avgSalByDept);

//        highest paid in each dept
        Map<String,Optional<Employee>> deptHighPaid=employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))));
        System.out.println(deptHighPaid);

//        lowest paid in each dept
       Map<String,Optional<Employee>> lowPaidEachDept= employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.minBy(Comparator.comparingDouble(Employee::getSalary))));
        System.out.println(lowPaidEachDept);

//        dept wise total sal
       Map<String,Double> deptWiseTotalSal= employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.summingDouble(Employee::getSalary)));
        System.out.println(deptWiseTotalSal);

//        dept wise emp names
       Map<String,List<String>> deptWiseEmpNames= employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.mapping(Employee::getName,Collectors.toList())));
        System.out.println(deptWiseEmpNames);
    }
}
class Employee{
    private String name;
    private Integer id;
    private String department;
    private double salary;


    public Employee(String name, Integer id, String department, double salary) {
        this.name = name;
        this.id = id;
        this.department = department;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee - {id=" + id + ", name='" + name + "', dept='" + department+ "', salary=" + salary + "}";
    }
}

