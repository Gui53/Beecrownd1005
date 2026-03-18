
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        //programas não são alterados, são refatorados

        Scanner sc = new Scanner(System.in);

        double A, B, MEDIA;

        A = sc.nextDouble();
        B = sc.nextDouble();
        
        MEDIA = ((A*3.5) + (B*7.5)) / 11;
                
        System.out.printf("MEDIA = %.5f\n    ", MEDIA);
    }
}
