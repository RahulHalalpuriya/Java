import java.util.Scanner;

class OccurrencesForEach {
    public static void main(String[] args) {
        Scanner user = new Scanner(System.in);
        System.out.println("welcome");
        int[] arr = ArrayUtility.inputArray();
        System.out.print("Enter your number want to search:  ");
        int num = user.nextInt();
        int occ = 0;
        for (int numArr : arr) {
            if (numArr == num) {
                occ++;
            }
        }
        System.out.println("Your element was found : " + occ + " times");

    }
}
