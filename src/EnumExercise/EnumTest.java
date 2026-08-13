package EnumExercise;
class EnumTest {
   public static void main(String[] args) {
       System.out.println("Printing all the days of the week ");
       for (Days days : Days.values()) {
           System.out.printf("%s : %s\n", days,days.getType());
       }
    }
}
