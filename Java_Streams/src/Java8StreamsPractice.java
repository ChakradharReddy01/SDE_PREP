import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Java8StreamsPractice {

    // ============================================================
    // PRE-BUILT CLASSES
    // ============================================================

    static class Employee {
        private int id;
        private String name;
        private String department;
        private String city;
        private double salary;
        private int age;
        private List<String> skills;

        public Employee(int id, String name, String department,
                        String city, double salary, int age,
                        List<String> skills) {
            this.id = id;
            this.name = name;
            this.department = department;
            this.city = city;
            this.salary = salary;
            this.age = age;
            this.skills = skills;
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public String getDepartment() {
            return department;
        }

        public String getCity() {
            return city;
        }

        public double getSalary() {
            return salary;
        }

        public int getAge() {
            return age;
        }

        public List<String> getSkills() {
            return skills;
        }

        @Override
        public String toString() {
            return "Employee{" +
                    "id=" + id +
                    ", name='" + name + '\'' +
                    ", department='" + department + '\'' +
                    ", city='" + city + '\'' +
                    ", salary=" + salary +
                    ", age=" + age +
                    ", skills=" + skills +
                    '}';
        }
    }


    static class Department {
        private String name;
        private String location;

        public Department(String name, String location) {
            this.name = name;
            this.location = location;
        }

        public String getName() {
            return name;
        }

        public String getLocation() {
            return location;
        }

        @Override
        public String toString() {
            return name + " - " + location;
        }
    }


    static class Product {
        private int id;
        private String name;
        private String category;
        private double price;

        public Product(int id, String name, String category, double price) {
            this.id = id;
            this.name = name;
            this.category = category;
            this.price = price;
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public String getCategory() {
            return category;
        }

        public double getPrice() {
            return price;
        }

        @Override
        public String toString() {
            return name + " - " + category + " - " + price;
        }
    }


    public static void main(String[] args) {

        // ============================================================
        // SAMPLE DATA
        // ============================================================

        List<Employee> employees = Arrays.asList(

                new Employee(
                        101, "John", "IT", "Bangalore",
                        90000, 30,
                        Arrays.asList("Java", "Spring", "SQL")
                ),

                new Employee(
                        102, "Alice", "HR", "Hyderabad",
                        60000, 28,
                        Arrays.asList("Recruitment", "Excel")
                ),

                new Employee(
                        103, "Bob", "IT", "Bangalore",
                        120000, 35,
                        Arrays.asList("Java", "AWS", "Docker")
                ),

                new Employee(
                        104, "David", "Finance", "Mumbai",
                        80000, 40,
                        Arrays.asList("Excel", "Accounting")
                ),

                new Employee(
                        105, "Emma", "IT", "Pune",
                        110000, 32,
                        Arrays.asList("Java", "Spring Boot", "Microservices")
                ),

                new Employee(
                        106, "Sophia", "HR", "Bangalore",
                        70000, 30,
                        Arrays.asList("Recruitment", "Communication")
                ),

                new Employee(
                        107, "Mike", "Finance", "Hyderabad",
                        95000, 38,
                        Arrays.asList("Accounting", "Excel", "SQL")
                ),

                new Employee(
                        108, "John", "IT", "Bangalore",
                        90000, 30,
                        Arrays.asList("Java", "Spring")
                )
        );


        List<Integer> numbers =
                Arrays.asList(10, 5, 20, 20, 30, 5, 40, 50, 10, 60);


        List<String> names =
                Arrays.asList(
                        "John",
                        "Alice",
                        "Bob",
                        "David",
                        "John",
                        "Emma",
                        "Bob",
                        "Sophia"
                );


        List<String> words =
                Arrays.asList(
                        "java",
                        "spring",
                        "boot",
                        "java",
                        "microservices",
                        "spring"
                );


        String str = "SWISS";


        // ============================================================
        // LEVEL 1 — BASIC STREAM QUESTIONS
        // ============================================================

        // Q1. Print all numbers using streams.
        System.out.println(1);
        numbers.stream().forEach(System.out::println);


        // Q2. Print all employees using streams.
        System.out.println(2);
        employees.stream().forEach(System.out::println);


        // Q3. Print all employee names.
        System.out.println(3);
        employees.stream().forEach(x->System.out.println(x.getName()));


        // Q4. Print all employee salaries.
        System.out.println(4);
        employees.stream().map(x->x.getSalary()).forEach(System.out::println);


        // Q5. Print numbers greater than 20.
        System.out.println(5);
        numbers.stream().filter(x->x>20).forEach(System.out::println);


        // Q6. Print employees whose salary is greater than 80,000.
        System.out.println(6);
        employees.stream().filter(x->x.getSalary()>=80000).forEach(System.out::println);

        // Q7. Print employees from IT department.
        System.out.println(7);
        employees.stream().filter(x->x.getDepartment().equals("IT")).forEach(System.out::println);


        // Q8. Print employees from Bangalore.


        // Q9. Print employees whose age is greater than 30.


        // Q10. Print employees whose name starts with "A".
        System.out.println(10);
        employees.stream().filter(x->x.getName().startsWith("A")).forEach(System.out::println);


        // Q11. Print employees whose name ends with "n".
        System.out.println(11);
        employees.stream().filter(x->x.getName().endsWith("A")).forEach(System.out::println);


        // Q12. Print names having length greater than 4.
        System.out.println(12);
        employees.stream().filter(x->x.getName().length()>4).forEach(System.out::println);


        // Q13. Convert all names to uppercase.
        System.out.println(13);
        employees.stream().map(x->x.getName().toUpperCase()).forEach(System.out::println);


        // Q14. Convert all names to lowercase.
        System.out.println(14);
        employees.stream().map(x->x.getName().toLowerCase()).forEach(System.out::println);


        // Q15. Count employees.
        System.out.println(15);
        long emp_count=employees.stream().count();
        System.out.println(emp_count+"  emp_count");

        // Q16. Count employees in IT department.
        long it_count=employees.stream().filter(x->x.getDepartment().equals("IT")).count();
        System.out.println("it_count ="+it_count);


        // Q17. Count employees with salary > 80,000.
        System.out.println(17);
        long Salary_count = employees.stream().filter(x -> x.getSalary() >= 80000).count();


        // Q18. Find the minimum number.
        System.out.println(18);
        int min_num=numbers.stream().min(Integer::compareTo).get();
        System.out.println("Min_num=="+min_num);


        // Q19. Find the maximum number.
        int max_num=numbers.stream().max(Integer::compareTo).get();
        System.out.println("max_num=="+max_num);


        // Q20. Find minimum employee salary.
        System.out.println(20);
        double min_sal=employees.stream().mapToDouble(Employee::getSalary).min().orElse(0.0);
        System.out.println("min_sal=="+min_sal);


        // Q21. Find maximum employee salary.
        System.out.println(21);
        double max_sal=employees.stream().mapToDouble(Employee::getSalary).max().getAsDouble();
        System.out.println("max_sal=="+max_sal);
        double max_diff_sal=employees.stream().max(Comparator.comparing(Employee::getSalary)).get().getSalary();
        System.out.println("max_sal_emp=="+max_diff_sal);


        // Q22. Find employee with minimum salary.
        System.out.println(22);
        Employee min_sal_emp=employees.stream().min(Comparator.comparing(Employee::getSalary)).orElse(null);
        System.out.println("min_sal_emp=="+min_sal_emp);


        // Q23. Find employee with maximum salary.
        Employee max_sal_emp=employees.stream().max(Comparator.comparing(Employee::getSalary)).orElse(null);
        System.out.println("max_sal_emp=="+max_sal_emp);


        // Q24. Find sum of all numbers.
        System.out.println(24);
        int sum=numbers.stream().mapToInt(Integer::intValue).sum();
        System.out.println("sum=="+sum);


        // Q25. Find average of numbers.
        System.out.println(25);
        double average=numbers.stream().mapToInt(Integer::intValue).average().orElse(0.0);
        System.out.println("average=="+average);


        // Q26. Find average employee salary.


        // Q27. Check whether any employee belongs to IT.


        // Q28. Check whether all employees have salary > 50,000.


        // Q29. Check whether no employee belongs to Legal department.


        // Q30. Find first employee.


        // Q31. Find any employee from IT.


        // Q32. Skip first 3 numbers.


        // Q33. Get first 5 numbers.


        // Q34. Sort numbers ascending.


        // Q35. Sort numbers descending.


        // Q36. Sort employee names alphabetically.


        // Q37. Sort employees by salary.


        // Q38. Sort employees by salary descending.


        // Q39. Sort employees by age.


        // Q40. Sort employees by name.


        // ============================================================
        // LEVEL 2 — DISTINCT / DUPLICATES
        // ============================================================

        // Q41. Find distinct numbers.


        // Q42. Find duplicate numbers.


        // Q43. Find duplicate names.


        // Q44. Find unique names.


        // Q45. Find numbers occurring only once.


        // Q46. Find numbers occurring more than once.


        // Q47. Remove duplicate strings.


        // Q48. Remove duplicate employees based on employee name.


        // Q49. Remove duplicate employees based on employee ID.


        // Q50. Find the first duplicate number.


        // Q51. Find the first non-repeated number.


        // Q52. Find the first repeated character in a String.


        // Q53. Find the first non-repeated character in a String.


        // ============================================================
        // LEVEL 3 — MAP
        // ============================================================

        // Q54. Convert List<Integer> into List<String>.


        // Q55. Square every number.


        // Q56. Convert employee names into uppercase.


        // Q57. Get employee IDs.


        // Q58. Get employee names.


        // Q59. Get employee salaries.


        // Q60. Convert employees into names using map().


        // Q61. Convert names into their lengths.


        // Q62. Convert numbers into even/odd strings.


        // Q63. Extract first character of every employee name.


        // Q64. Extract department names.


        // Q65. Convert employee names into their first letter.


        // ============================================================
        // LEVEL 4 — FLATMAP
        // ============================================================

        // Q66. Print all employee skills.


        // Q67. Get distinct employee skills.


        // Q68. Count total number of skills.


        // Q69. Find employees having "Java" skill.


        // Q70. Find all employees who know Java.


        // Q71. Find all employees who know SQL.


        // Q72. Find all unique skills.


        // Q73. Count frequency of each skill.


        // Q74. Find the most common skill.


        // Q75. Find skills sorted alphabetically.


        // Q76. Convert List<List<Integer>> into List<Integer>.


        // Example:
        // [[1,2], [3,4], [5,6]]
        // Output:
        // [1,2,3,4,5,6]


        // Q77. Flatten nested lists and remove duplicates.


        // Q78. Flatten nested lists and find maximum.


        // Q79. Flatten nested lists and find sum.


        // ============================================================
        // LEVEL 5 — COLLECTORS
        // ============================================================

        // Q80. Convert stream to List.


        // Q81. Convert stream to Set.


        // Q82. Convert employee names into Set.


        // Q83. Convert employee names into comma-separated String.


        // Q84. Convert employee names into a single String using joining().


        // Q85. Find total salary using summingDouble().


        // Q86. Find average salary using averagingDouble().


        // Q87. Find maximum salary using maxBy().


        // Q88. Find minimum salary using minBy().


        // Q89. Count employees using counting().


        // ============================================================
        // LEVEL 6 — GROUPINGBY
        // ============================================================

        // Q90. Group employees by department.


        // Q91. Group employees by city.


        // Q92. Count employees in each department.


        // Q93. Count employees in each city.


        // Q94. Find average salary by department.


        // Q95. Find maximum salary by department.


        // Q96. Find minimum salary by department.


        // Q97. Find total salary by department.


        // Q98. Find employees grouped by age.


        // Q99. Group employees by department and get employee names.


        // Q100. Group employees by department and calculate average age.


        // Q101. Group employees by department and calculate total salary.


        // Q102. Group employees by city and count them.


        // Q103. Group employees by department and then by city.


        // Q104. Group employees by department and find highest-paid employee.


        // Q105. Group employees by department and find lowest-paid employee.


        // Q106. Group employees by department and get salaries as List.


        // ============================================================
        // LEVEL 7 — PARTITIONINGBY
        // ============================================================

        // Q107. Partition employees based on salary > 80,000.


        // Q108. Partition employees based on age > 30.


        // Q109. Partition numbers into even and odd.


        // Q110. Partition employees based on IT / non-IT.


        // Q111. Partition employees based on salary > 1 lakh
        //      and count each group.


        // ============================================================
        // LEVEL 8 — COUNTING / FREQUENCY
        // ============================================================

        // Q112. Find frequency of each number.


        // Q113. Find frequency of each name.


        // Q114. Find frequency of each character in a String.


        // Q115. Find frequency of each word.


        // Q116. Find duplicate characters in a String.


        // Q117. Find duplicate words in a String.


        // Q118. Find unique characters in a String.


        // Q119. Find unique words in a String.


        // Q120. Find the most frequent character.


        // Q121. Find the least frequent character.


        // Q122. Find the most frequent number.


        // Q123. Find the second most frequent number.


        // ============================================================
        // LEVEL 9 — STRING STREAM QUESTIONS
        // ============================================================

        // Q124. Reverse a String using streams.


        // Q125. Count characters in a String.


        // Q126. Count vowels in a String.


        // Q127. Count consonants in a String.


        // Q128. Count digits in a String.


        // Q129. Count special characters.


        // Q130. Find duplicate characters.


        // Q131. Find non-repeated characters.


        // Q132. Find first non-repeated character.


        // Q133. Find first repeated character.


        // Q134. Find all repeated characters.


        // Q135. Find character with highest frequency.


        // Q136. Find character with lowest frequency.


        // Q137. Check whether String contains duplicate characters.


        // Q138. Check whether String contains only unique characters.


        // Q139. Find number of occurrences of each character.


        // Q140. Sort characters alphabetically.


        // Q141. Sort characters by frequency.


        // Q142. Remove duplicate characters from String.


        // Q143. Find longest word in a sentence.


        // Q144. Find shortest word in a sentence.


        // Q145. Find words having maximum length.


        // Q146. Count words in a sentence.


        // Q147. Find duplicate words from a sentence.


        // Q148. Find unique words from a sentence.


        // Q149. Convert every word into uppercase.


        // Q150. Sort words by length.


        // Q151. Sort words by length descending.


        // ============================================================
        // LEVEL 10 — NUMBER STREAM QUESTIONS
        // ============================================================

        // Q152. Find even numbers.


        // Q153. Find odd numbers.


        // Q154. Find prime numbers.


        // Q155. Find non-prime numbers.


        // Q156. Find numbers divisible by 3.


        // Q157. Find numbers divisible by both 3 and 5.


        // Q158. Find square of each number.


        // Q159. Find cube of each number.


        // Q160. Find sum of even numbers.


        // Q161. Find sum of odd numbers.


        // Q162. Find product of all numbers.


        // Q163. Find average of even numbers.


        // Q164. Find second highest number.


        // Q165. Find second lowest number.


        // Q166. Find third highest number.


        // Q167. Find Nth highest number.


        // Q168. Find Nth lowest number.


        // Q169. Find top 3 highest numbers.


        // Q170. Find bottom 3 numbers.


        // Q171. Find top 3 distinct numbers.


        // Q172. Find sum of top 3 numbers.


        // Q173. Find numbers whose frequency > 1.


        // Q174. Find numbers whose frequency == 1.


        // ============================================================
        // LEVEL 11 — NTH HIGHEST / LOWEST
        // ============================================================

        // Q175. Find second highest salary.


        // Q176. Find second lowest salary.


        // Q177. Find third highest salary.


        // Q178. Find Nth highest salary.


        // Q179. Find Nth lowest salary.


        // Q180. Find second highest salary employee.


        // Q181. Find third highest salary employee.


        // Q182. Find top 3 highest-paid employees.


        // Q183. Find bottom 3 lowest-paid employees.


        // Q184. Find second highest salary in IT.


        // Q185. Find third highest salary in IT.


        // Q186. Find second highest salary in every department.


        // Q187. Find highest salary in every department.


        // Q188. Find lowest salary in every department.


        // Q189. Find top 3 salaries in every department.


        // ============================================================
        // LEVEL 12 — SORTING PATTERNS
        // ============================================================

        // Q190. Sort employees by salary ascending.


        // Q191. Sort employees by salary descending.


        // Q192. Sort employees by name ascending.


        // Q193. Sort employees by name descending.


        // Q194. Sort employees by age ascending.


        // Q195. Sort employees by age descending.


        // Q196. Sort by department and then salary.


        // Q197. Sort by department ascending and salary descending.


        // Q198. Sort by salary and then name.


        // Q199. Sort by name and then salary.


        // Q200. Sort employees by multiple fields:
        //      department -> salary -> name.


        // ============================================================
        // LEVEL 13 — OPTIONAL / NULL HANDLING
        // ============================================================

        // Q201. Find first element safely using Optional.


        // Q202. Find maximum salary safely using Optional.


        // Q203. Find employee by ID using Optional.


        // Q204. If employee does not exist, return default employee.


        // Q205. Find employee with salary > 2 lakh,
        //      otherwise return Optional.empty().


        // Q206. Get employee name using Optional.


        // Q207. Handle null values while finding max salary.


        // ============================================================
        // LEVEL 14 — REDUCE
        // ============================================================

        // Q208. Find sum using reduce().


        // Q209. Find multiplication using reduce().


        // Q210. Find maximum using reduce().


        // Q211. Find minimum using reduce().


        // Q212. Concatenate strings using reduce().


        // Q213. Find total salary using reduce().


        // Q214. Find longest string using reduce().


        // ============================================================
        // LEVEL 15 — MAP VS FLATMAP
        // ============================================================

        // Q215. Convert Employee -> Employee Name using map.


        // Q216. Convert Employee -> List<String> skills using map.


        // Q217. Get all skills from all employees using flatMap.


        // Q218. Explain and implement the difference between:
        //
        // map()
        // flatMap()


        // ============================================================
        // LEVEL 16 — ADVANCED GROUPING
        // ============================================================

        // Q219. Department -> Number of employees.


        // Q220. Department -> Average salary.


        // Q221. Department -> Maximum salary.


        // Q222. Department -> Minimum salary.


        // Q223. Department -> Total salary.


        // Q224. Department -> Highest-paid employee.


        // Q225. Department -> Lowest-paid employee.


        // Q226. Department -> Employee names.


        // Q227. Department -> Distinct cities.


        // Q228. Department -> Count of employees earning > 80K.


        // Q229. Department -> Employees sorted by salary.


        // Q230. Department -> Top 2 employees by salary.


        // ============================================================
        // LEVEL 17 — ADVANCED INTERVIEW QUESTIONS
        // ============================================================

        // Q231. Find the highest-paid employee.


        // Q232. Find the second highest-paid employee.


        // Q233. Find highest-paid employee from each department.


        // Q234. Find second highest-paid employee from each department.


        // Q235. Find department having highest average salary.


        // Q236. Find department having maximum total salary.


        // Q237. Find department with maximum number of employees.


        // Q238. Find city having maximum number of employees.


        // Q239. Find city having highest average salary.


        // Q240. Find employees earning more than department average.


        // Q241. Find employees earning more than company average.


        // Q242. Find employees whose salary is equal to the
        //      maximum salary of their department.


        // Q243. Find employees who have the same salary.


        // Q244. Find employees having duplicate names.


        // Q245. Find employees with unique names.


        // Q246. Find departments having more than 2 employees.


        // Q247. Find departments having average salary > 90K.


        // Q248. Find employees who have at least 2 skills.


        // Q249. Find employees who know both Java and Spring.


        // Q250. Find employees who know Java but not AWS.


        // Q251. Find employees having the maximum number of skills.


        // Q252. Find employees having the minimum number of skills.


        // ============================================================
        // LEVEL 18 — JOIN-LIKE STREAM QUESTIONS
        // ============================================================

        List<Department> departments = Arrays.asList(
                new Department("IT", "Bangalore"),
                new Department("HR", "Hyderabad"),
                new Department("Finance", "Mumbai"),
                new Department("Sales", "Delhi")
        );


        // Q253. Join employees with departments based on department name.


        // Q254. Find employees whose department exists
        //      in department list.


        // Q255. Find departments having no employees.


        // Q256. Find employees whose department does not exist
        //      in department list.


        // ============================================================
        // LEVEL 19 — PRODUCT QUESTIONS
        // ============================================================

        List<Product> products = Arrays.asList(
                new Product(1, "Laptop", "Electronics", 80000),
                new Product(2, "Phone", "Electronics", 50000),
                new Product(3, "Chair", "Furniture", 10000),
                new Product(4, "Table", "Furniture", 20000),
                new Product(5, "Monitor", "Electronics", 30000),
                new Product(6, "Desk", "Furniture", 15000)
        );


        // Q257. Find most expensive product.


        // Q258. Find cheapest product.


        // Q259. Find second most expensive product.


        // Q260. Group products by category.


        // Q261. Find average price by category.


        // Q262. Find maximum price by category.


        // Q263. Find total price by category.


        // Q264. Find top 2 products in each category.


        // Q265. Find category having highest average price.


        // Q266. Sort products by price descending.


        // Q267. Find products whose price > 20,000.


        // ============================================================
        // LEVEL 20 — MULTIPLE CONDITIONS
        // ============================================================

        // Q268. Find IT employees earning > 1 lakh.


        // Q269. Find Bangalore employees earning > 80K.


        // Q270. Find employees aged between 30 and 40.


        // Q271. Find employees from IT or Finance.


        // Q272. Find employees NOT from IT.


        // Q273. Find employees from Bangalore AND IT.


        // Q274. Find employees from Bangalore OR Hyderabad.


        // Q275. Find employees whose salary is between 70K and 1 lakh.


        // ============================================================
        // LEVEL 21 — DATE / OBJECT STYLE QUESTIONS
        // ============================================================

        // Q276. Create a list of transactions and find total amount.


        // Q277. Find transactions above a given amount.


        // Q278. Find transaction with maximum amount.


        // Q279. Group transactions by year.


        // Q280. Group transactions by month.


        // Q281. Find average transaction amount by month.


        // Q282. Find highest transaction for each month.


        // Q283. Find top 3 transactions.


        // ============================================================
        // LEVEL 22 — STRING / ANAGRAM PATTERNS
        // ============================================================

        // Q284. Check whether two strings are anagrams using streams.


        // Q285. Group words that are anagrams.


        // Example:
        //
        // ["eat", "tea", "tan", "ate", "nat", "bat"]
        //
        // Expected groups:
        //
        // [eat, tea, ate]
        // [tan, nat]
        // [bat]


        // Q286. Find duplicate anagram groups.


        // Q287. Find palindrome strings from a list.


        // Q288. Find longest palindrome.


        // Q289. Find strings starting and ending with same character.


        // ============================================================
        // LEVEL 23 — ARRAY + STREAM QUESTIONS
        // ============================================================

        int[] arr = {10, 20, 5, 20, 30, 5, 40};

        // Q290. Convert int[] to stream.


        // Q291. Find sum of array.


        // Q292. Find maximum array element.


        // Q293. Find minimum array element.


        // Q294. Find distinct array elements.


        // Q295. Find duplicate array elements.


        // Q296. Find second highest array element.


        // Q297. Find even elements.


        // Q298. Find odd elements.


        // Q299. Sort array using streams.


        // Q300. Convert array to List.


        // ============================================================
        // LEVEL 24 — PRIMITIVE STREAMS
        // ============================================================

        // Q301. Use IntStream to print 1 to 10.


        // Q302. Find sum from 1 to 100.


        // Q303. Find even numbers from 1 to 100.


        // Q304. Find odd numbers from 1 to 100.


        // Q305. Find squares from 1 to 10.


        // Q306. Find numbers divisible by 3 from 1 to 100.


        // Q307. Find average from 1 to 100.


        // Q308. Find maximum from IntStream.


        // Q309. Find minimum from IntStream.


        // Q310. Generate first 10 numbers of a sequence.


        // ============================================================
        // LEVEL 25 — LIMIT / SKIP / PAGINATION
        // ============================================================

        // Q311. Get first 10 employees.


        // Q312. Skip first 5 employees.


        // Q313. Implement page 1 with page size 3.


        // Q314. Implement page 2 with page size 3.


        // Q315. Get top 5 highest-paid employees.


        // Q316. Get top 3 youngest employees.


        // Q317. Get top 3 oldest employees.


        // ============================================================
        // LEVEL 26 — MATCHING
        // ============================================================

        // Q318. Check if any employee earns > 1 lakh.


        // Q319. Check if all employees earn > 50K.


        // Q320. Check if none of the employees belongs to Sales.


        // Q321. Check if any employee knows Java.


        // Q322. Check if all IT employees know Java.


        // ============================================================
        // LEVEL 27 — STREAM CREATION
        // ============================================================

        // Q323. Create stream from List.


        // Q324. Create stream from Set.


        // Q325. Create stream from Array.


        // Q326. Create stream from primitive array.


        // Q327. Create stream using Stream.of().


        // Q328. Create infinite stream using iterate().


        // Q329. Create infinite stream using generate().


        // Q330. Generate first 10 even numbers.


        // ============================================================
        // LEVEL 28 — INTERVIEW TRICK QUESTIONS
        // ============================================================

        // Q331. What happens if you reuse a Stream after terminal operation?
        //      Demonstrate with code.


        // Q332. Demonstrate lazy evaluation of streams.


        // Q333. Demonstrate intermediate vs terminal operations.


        // Q334. Demonstrate short-circuiting using findFirst().


        // Q335. Demonstrate short-circuiting using anyMatch().


        // Q336. Compare findFirst() and findAny().


        // Q337. Demonstrate peek().


        // Q338. Explain why peek() should not normally be used
        //      for business logic.


        // Q339. Demonstrate sequential stream.


        // Q340. Demonstrate parallel stream.


        // Q341. Compare stream() and parallelStream().


        // Q342. Demonstrate order difference in parallel stream.


        // Q343. Demonstrate unordered().


        // ============================================================
        // LEVEL 29 — PARALLEL STREAM
        // ============================================================

        // Q344. Print numbers using parallelStream().


        // Q345. Find sum using parallel stream.


        // Q346. Find maximum using parallel stream.


        // Q347. Demonstrate forEach() vs forEachOrdered().


        // Q348. Explain why shared mutable state is dangerous
        //      in parallel streams.


        // ============================================================
        // LEVEL 30 — REAL INTERVIEW DATA QUESTIONS
        // ============================================================

        // Q349. Given employees, find the employee with
        //      the second-highest salary.


        // Q350. Find second-highest salary without sorting.


        // Q351. Find highest salary in each department.


        // Q352. Find second-highest salary in each department.


        // Q353. Find employees whose salary is greater than
        //      their department's average salary.


        // Q354. Find department with highest average salary.


        // Q355. Find department with maximum employees.


        // Q356. Find employees sharing the same name.


        // Q357. Find employees sharing the same salary.


        // Q358. Find duplicate employee records.


        // Q359. Remove duplicate employee records.


        // Q360. Find employees having the same name but
        //      different salaries.


        // Q361. Find highest-paid employee in Bangalore.


        // Q362. Find highest-paid IT employee.


        // Q363. Find average salary of IT employees.


        // Q364. Find total salary of employees older than 30.


        // Q365. Find youngest employee in each department.


        // Q366. Find oldest employee in each department.


        // Q367. Find department-wise employee count.


        // Q368. Find city-wise employee count.


        // Q369. Find city having highest average salary.


        // Q370. Find employees having more than 2 skills.


        // Q371. Find the most common skill among employees.


        // Q372. Find all unique skills across employees.


        // Q373. Find employees who know Java and Spring.


        // Q374. Find employees who know Java but don't know AWS.


        // Q375. Find employees with exactly 2 skills.


        // ============================================================
        // LEVEL 31 — VERY COMMON STRING INTERVIEW QUESTIONS
        // ============================================================

        // Q376. Reverse each word of a sentence using streams.


        // Q377. Reverse entire String using streams.


        // Q378. Find first non-repeated character.


        // Q379. Find first repeated character.


        // Q380. Find all duplicate characters.


        // Q381. Find all unique characters.


        // Q382. Count each character.


        // Q383. Count each word.


        // Q384. Find duplicate words.


        // Q385. Find unique words.


        // Q386. Find most frequent character.


        // Q387. Find second most frequent character.


        // Q388. Find longest word.


        // Q389. Find second longest word.


        // Q390. Find shortest word.


        // Q391. Sort words by length.


        // Q392. Find words occurring more than once.


        // ============================================================
        // LEVEL 32 — COLLECTION CONVERSION
        // ============================================================

        // Q393. List -> Set


        // Q394. Set -> List


        // Q395. List -> Map


        // Q396. Employee List -> Map<id, Employee>


        // Q397. Employee List -> Map<name, Employee>


        // Q398. Handle duplicate keys while converting List -> Map.


        // Q399. Convert Map -> List.


        // Q400. Convert Map keys into List.


        // Q401. Convert Map values into List.


        // Q402. Sort Map by keys using streams.


        // Q403. Sort Map by values using streams.


        // ============================================================
        // LEVEL 33 — MAP QUESTIONS
        // ============================================================

        Map<String, Integer> marks = new HashMap<>();

        marks.put("John", 80);
        marks.put("Alice", 90);
        marks.put("Bob", 70);
        marks.put("David", 95);


        // Q404. Print all Map keys using streams.


        // Q405. Print all Map values using streams.


        // Q406. Find student with highest marks.


        // Q407. Find student with lowest marks.


        // Q408. Sort Map by keys.


        // Q409. Sort Map by values.


        // Q410. Find second-highest marks.


        // Q411. Find students scoring > 80.


        // Q412. Calculate average marks.


        // ============================================================
        // LEVEL 34 — COMPLEX MULTI-STEP QUESTIONS
        // ============================================================

        // Q413. Get names of top 3 highest-paid IT employees.


        // Q414. Find the department of the highest-paid employee.


        // Q415. Find the city of the highest-paid employee.


        // Q416. Find the highest salary among employees
        //      who know Java.


        // Q417. Find second-highest salary among employees
        //      who know Java.


        // Q418. Find average salary of employees who know Java.


        // Q419. Find department with highest-paid Java developer.


        // Q420. Find top 2 Java-skilled employees in each department.


        // Q421. Find employees whose salary is above
        //      the average salary of all employees.


        // Q422. Find employees whose salary is below
        //      the average salary of their department.


        // Q423. Find departments where every employee earns
        //      more than 50K.


        // Q424. Find departments where at least one employee
        //      earns more than 1 lakh.


        // Q425. Find departments where no employee earns
        //      below 50K.


        // ============================================================
        // LEVEL 35 — REAL-WORLD API / DATABASE STYLE
        // ============================================================

        // Q426. Given a list of employees from DB,
        //      remove duplicate records based on employee ID.


        // Q427. Remove duplicate records based on employee name.


        // Q428. Keep the employee with highest salary when
        //      duplicate names exist.


        // Q429. Convert employee list into Map<department, count>.


        // Q430. Convert employee list into
        //      Map<department, averageSalary>.


        // Q431. Convert employee list into
        //      Map<department, highestSalary>.


        // Q432. Find employees whose department is null.


        // Q433. Find employees whose name is null.


        // Q434. Safely process null employee values.


        // Q435. Remove null values from a collection.


        // ============================================================
        // LEVEL 36 — ADVANCED COLLECTORS
        // ============================================================

        // Q436. Use groupingBy() with counting().


        // Q437. Use groupingBy() with mapping().


        // Q438. Use groupingBy() with averagingDouble().


        // Q439. Use groupingBy() with summingDouble().


        // Q440. Use groupingBy() with maxBy().


        // Q441. Use groupingBy() with minBy().


        // Q442. Use partitioningBy() with counting().


        // Q443. Use partitioningBy() with mapping().


        // Q444. Use collectingAndThen().


        // Q445. Find highest-paid employee using
        //      collectingAndThen().


        // Q446. Use toMap() with duplicate-key merge function.


        // ============================================================
        // LEVEL 37 — STREAM DEBUGGING
        // ============================================================

        // Q447. Identify why the following does not print anything:
        //
        // employees.stream()
        //          .filter(e -> e.getSalary() > 100000);


        // Q448. Fix the above using a terminal operation.


        // Q449. Explain why this fails:
        //
        // Stream<Employee> stream = employees.stream();
        // stream.count();
        // stream.forEach(System.out::println);


        // Q450. Fix it by creating a new stream.


        // ============================================================
        // LEVEL 38 — STREAM THEORY + CODING
        // ============================================================

        // Q451. Demonstrate filter().


        // Q452. Demonstrate map().


        // Q453. Demonstrate flatMap().


        // Q454. Demonstrate distinct().


        // Q455. Demonstrate sorted().


        // Q456. Demonstrate limit().


        // Q457. Demonstrate skip().


        // Q458. Demonstrate peek().


        // Q459. Demonstrate mapToInt().


        // Q460. Demonstrate mapToDouble().


        // Q461. Demonstrate reduce().


        // Q462. Demonstrate collect().


        // Q463. Demonstrate findFirst().


        // Q464. Demonstrate findAny().


        // Q465. Demonstrate anyMatch().


        // Q466. Demonstrate allMatch().


        // Q467. Demonstrate noneMatch().


        // Q468. Demonstrate count().


        // Q469. Demonstrate min().


        // Q470. Demonstrate max().


        // ============================================================
        // FINAL MIXED INTERVIEW CHALLENGES
        // ============================================================

        // Q471. Find first non-repeated character in "SWISS".


        // Q472. Find first repeated character in "SWISS".


        // Q473. Find duplicate numbers from a List.


        // Q474. Find unique numbers from a List.


        // Q475. Find second-highest number.


        // Q476. Find third-highest number.


        // Q477. Find Nth-highest number.


        // Q478. Find second-highest salary.


        // Q479. Find highest salary per department.


        // Q480. Find second-highest salary per department.


        // Q481. Find employees above department average.


        // Q482. Find department with highest average salary.


        // Q483. Find department with highest employee count.


        // Q484. Find duplicate employee names.


        // Q485. Remove duplicate employees.


        // Q486. Find most frequent character.


        // Q487. Find most frequent word.


        // Q488. Find longest word.


        // Q489. Find shortest word.


        // Q490. Find all anagrams.


        // Q491. Flatten nested lists.


        // Q492. Find unique skills.


        // Q493. Find most common skill.


        // Q494. Find employees having Java skill.


        // Q495. Find employees having Java + Spring skill.


        // Q496. Find top 3 employees by salary.


        // Q497. Find top 2 employees per department.


        // Q498. Find department-wise average salary.


        // Q499. Find city-wise employee count.


        // Q500. Find employee with maximum number of skills.


        // ============================================================
        // END
        // ============================================================
    }
}