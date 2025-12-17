import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
        /**
         * Given an integer n, return a string array 'answer' (1-indexed) where:
         * 
         * answer[i] == 'FizzBuzz' if i is divisible by 3 and 5
         * answer[i] == 'Fizz' if i is divisible by 3
         * answer[i] == 'Buzz' if i is divisible by 5
         * answer[i] == i(as a string) if none of the above conditions are true.
         */
        System.out.println("Hello, World!");
        Solution solution = new Solution();
        int n = 15;
        List<String> result = solution.fizzBuzz(n);
        System.out.println("The n given is:" + n + " and the solution looks like: ");
        result.forEach(System.out::println);
    }
}
