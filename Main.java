import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String parameter1 = "ABDEFGABEF";
        Set<String> process = process(parameter1);
        System.out.println(process);

        String parameter2 = "BBBB";
        process = process(parameter2);
        System.out.println(process);

        String parameter3 = "GEEKSFORGEEKS";
        process = process(parameter3);
        System.out.println(process);
    }

    public static Set<String> process(String input) {
        char[] chars = input.toCharArray();
        Set<String> result = new HashSet<>();
        int lenght = 0;
        int lastNotRepeated = 0;
        Map<Character, Integer> lastPosition = new HashMap<>();
        for(int i = 0; i < chars.length; i++){
            char currentChar = chars[i];
            Integer position = lastPosition.get(currentChar);
            if (position != null) {
                int currentLength = i - Math.min(position, lastNotRepeated);
                if (currentLength > lenght) {
                    lenght = currentLength;
                    result.clear();
                }

                if (currentLength == lenght) {
                    result.add(input.substring(position + 1, i + 1));
                }
                lastNotRepeated = position;
            }
            lastPosition.put(currentChar, i);
        }
        return result;
    }
}


/*Length of the longest substring without repeating characters
Given a string str, find the length of the longest substring without repeating characters.

Example:
     0123456789
For “ABDEFGABEF”, the longest substring are “BDEFGA” and “DEFGAB”, with length 6.

For “BBBB” the longest substring is “B”, with length 1.

For “GEEKSFORGEEKS”, there are two longest substrings shown in the below diagrams, with length 7
*/