import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Day1Jarian {
    public static int loc = 50;
    public static int zeros = 0;
    public static int line = 1;

    public static void main(String[] args) throws FileNotFoundException{
        File file = new File("src/Day1Input.txt");
        Scanner scanner = new Scanner(file);

        while (scanner.hasNext()) {
            //rotate(scanner.next());
            rotateP2(scanner.next());
        }
        System.out.println(zeros);
    }

    public static void rotate(String str) {
        System.out.println(line + ": " + loc + " -> ");
        if(str.substring(0,1).equals("R")) {
            loc += Integer.parseInt(str.substring(1));
            loc %= 100;
        } else {
            loc -= Integer.parseInt(str.substring(1));
            if(loc < 0) {
                loc = (100 + (loc % 100)) % 100;
            }
        }
        System.out.println(loc);
        line++;
        if(loc == 0) {
            zeros++;
        }
    }

    public static void rotateP2(String str) {
        int rotation = Integer.parseInt(str.substring(1));
        if(str.substring(0,1).equals("R")) {
            while(rotation > 0) {
                loc++;
                loc %= 100;
                if(loc == 0) {
                    zeros++;
                }
                rotation--;
            }
        } else {
            while(rotation > 0) {
                loc--;
                if(loc == 0) {
                    zeros++;
                }
                if(loc == -1) {
                    loc = 99;
                }
                rotation--;
            }
        }
    }
}