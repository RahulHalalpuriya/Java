 import java.util.Arrays;
 import java.util.Collections;
 import java.util.List;
class Frequency {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(2,35,5,6,5,5,4,2,2,5,6);
        System.out.println(Collections.frequency(list, 6));
        System.out.println(Collections.frequency(list, 5));
        System.out.println(Collections.frequency(list, 2));

    }
}
