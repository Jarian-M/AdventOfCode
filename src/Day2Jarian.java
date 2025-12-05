import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Day2Jarian {
    public static void main(String[] args) throws FileNotFoundException{
        File file = new File("src/Day2Input.txt");
        Scanner scanner = new Scanner(file);
        long invalids = 0;
        String str = scanner.next();
        String[] tokens = str.split(",");
        for(String range: tokens) {
            int dash = range.indexOf("-");
            String low = range.substring(0, dash);
            String high = range.substring(dash + 1);
            long start = Long.parseLong(low);
            long end = Long.parseLong(high);
            while (start <= end) {
                invalids += checkAll(start + "");
                start++;
            }
        }
        System.out.println(invalids);
    }

    public static long isInvalid(String s) {
        if(s.length() % 2 != 0) return 0;

    }

    public static void checkAll(String s) {
        for (int i = 1; i <= s.length() / 2; i++) {
            long toAdd = isInvalid(s, i);
            if(toAdd > 0) return toAdd;
        }
    }
}
