import javax.crypto.spec.PSource;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class Day4Jarian {
    static String[][] arr = new String[136][136];

     public static void main(String[] args) throws FileNotFoundException {
         File f = new File("Day4.txt");
         Scanner s = new Scanner(f);
         for (int i = 0; i < 135; i++) {
             arr[0][i] = ".";
             arr[135][i] = ".";
         }
     }

    public static boolean accessible(int r, int c) {
        int rolls = 0;
        String roll = arr[r][c];
        if(roll.equals(".")) return false;
        if(arr[r-1][c-1].equals("@")) rolls++;
        if(arr[r-1][c].equals("@")) rolls++;
        if(arr[r-1][c+1].equals("@")) rolls++;
        if(arr[r][c-1].equals("@")) rolls++;
        if(arr[r][c+1].equals("@")) rolls++;
        if(arr[r+1][c-1].equals("@")) rolls++;
        if(arr[r+1][c].equals("@")) rolls++;
        if(arr[r+1][c+1].equals("@")) rolls++;
        return rolls < 4;

    }
}
