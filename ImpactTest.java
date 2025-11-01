import numberrangesummarizer.*;
import java.util.*;

public class ImpactTest implements NumberRangeSummarizer{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String stringOfNumbers = input.nextLine();
        input.close();
        ImpactTest test = new ImpactTest();
        System.out.println(test.summarizeCollection(test.collect(stringOfNumbers)));
    }

    @Override
    public Collection<Integer> collect(String input) {
        Collection<Integer> numbers = new ArrayList<>();
        try{
            String[] parts = input.split(",");
            for(String part : parts){
                numbers.add(Integer.parseInt(part.trim()));
            }
            return numbers;
        } catch (Exception e){
            // Handle any parsing errors
            System.out.println("Error in collecting numbers: " + e.getMessage());
            return null;
        }
    }

    @Override
   public String summarizeCollection(Collection<Integer> input) {
        if (input == null || input.isEmpty()) {
            return "";
        }

        // Convert to sorted list
        List<Integer> numbers = new ArrayList<>(input);
        Collections.sort(numbers);

        List<String> result = new ArrayList<>();
        int start = numbers.get(0);
        int prev = start;

        for (int i = 1; i < numbers.size(); i++) {
            int current = numbers.get(i);

            if (current != prev + 1) {
                // sequence ended
                if (start == prev) {
                    result.add(String.valueOf(start));
                } else {
                    result.add(start + "-" + prev);
                }
                start = current;
            }
            prev = current;
        }

        // Add the last sequence
        if (start == prev) {
            result.add(String.valueOf(start));
        } else {
            result.add(start + "-" + prev);
        }

        return String.join(", ", result);
    }
}