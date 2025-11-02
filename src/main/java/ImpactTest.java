import numberrangesummarizer.*;
import java.util.*;

public class ImpactTest implements NumberRangeSummarizer{

    @Override
    public Collection<Integer> collect(String input) {
        Collection<Integer> numbers = new ArrayList<>();
        try {
            if (input == null) {
                return null;
            }
            String trimmed = input.trim();
            if (trimmed.isEmpty()) {
                return numbers; // empty collection for empty input
            }

            String[] parts = trimmed.split(",");
            for (String part : parts) {
                String p = part.trim();
                if (p.isEmpty()) {
                    // empty token is invalid
                    return null;
                }
                numbers.add(Integer.parseInt(p));
            }
            return numbers;
        } catch (Exception e) {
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

            // Only break the sequence when there is a gap larger than 1
            // Duplicates (current == prev) should not break the sequence
            if (current > prev + 1) {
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