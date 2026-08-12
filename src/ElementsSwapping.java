import java.util.Arrays;
import java.util.List;

class ElementsSwapping {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(4, 5, 6, 34, 64, 4);
        System.out.println(list);
        swap(list, 2,5);
        System.out.println(list);
    }

    public static void swap(List<Integer> list, int x, int y) {
        int swap = list.get(x);
        list.set(x, list.get(y));
        list.set(y, swap);
    }
}