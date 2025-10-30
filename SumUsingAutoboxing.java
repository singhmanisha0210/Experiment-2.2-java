import java.util.*;

public class SumUsingAutoboxing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> numbers = new ArrayList<>();

        System.out.print("Enter integers separated by spaces: ");
        String input = sc.nextLine();

        // Split and parse using autoboxing
        String[] parts = input.split(" ");
        for (String s : parts) {
            // parseInt returns primitive int → autoboxed into Integer when added to list
            numbers.add(Integer.parseInt(s));
        }

        int sum = 0;
        for (Integer num : numbers) {
            // unboxing: Integer → int automatically
            sum += num;
        }

        System.out.println("Numbers: " + numbers);
        System.out.println("Sum = " + sum);
    }
}