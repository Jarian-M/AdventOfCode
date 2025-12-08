import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Stack;

public class Day3Jarian {
    public static void main(String[] args) throws FileNotFoundException {
        File f = new File("src/Day3Input.txt");
        Scanner s = new Scanner(f);

        long totalOutput = 0;

        while(s.hasNextLine()) {
            String bank = s.nextLine().trim();
            int digitsToPick = 12;
            int digitsToDrop = bank.length() - digitsToPick;

            Stack<Character> stack = new Stack<>();

            for(char digit : bank.toCharArray()) {
                while(!stack.isEmpty() && digitsToDrop > 0 && stack.peek() < digit) {
                    stack.pop();
                    digitsToDrop--;
                }
                stack.push(digit);
            }

            StringBuilder sb = new StringBuilder();
            for(int i = 0; i < digitsToPick; i++) {
                sb.append(stack.get(i));
            }

            long joltage = Long.parseLong(sb.toString());
            totalOutput += joltage;
        }

        s.close();
        System.out.println("Total output joltage: " + totalOutput);
    }
}