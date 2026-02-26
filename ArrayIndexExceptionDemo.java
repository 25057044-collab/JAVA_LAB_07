import java.util.Scanner;

public class ArrayIndexExceptionDemo {
    public static void main(String[] args) {
        try {
            int[] arr = new int[4];  // size = 4
            Scanner sc = new Scanner(System.in);

            System.out.println("Enter the numbers:");
            for (int i = 0; i <= 4; i++) {  // intentionally wrong (<=4)
                arr[i] = sc.nextInt();
            }

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception in thread \"main\" java.lang.ArrayIndexOutOfBoundsException:4");
        }
    }
}

