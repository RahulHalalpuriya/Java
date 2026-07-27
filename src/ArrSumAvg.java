 public class ArrSumAvg {
    public static void main(String[]args){
        System.out.println("Welcome to Array sum and average !");
        int [] numArr = ArrayUtility.inputArray();
        long sum = sum(numArr);
        int avg = average(numArr);
        System.out.println("sum of the number is : "+sum);
        System.out.println("average of the number is : "+avg);
    }

    public static long sum (int[] numArr){
        int i  = 0;
        int add = 0;
        while(i < numArr.length){
            add += numArr[i];
            i++;
        }
        return add;
    }
    public static int average(int[] numArr){
       long sum = sum(numArr);
       return (int)(sum / numArr.length);
    }
 }
