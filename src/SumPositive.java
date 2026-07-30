 class SumPositive {
    public static void main(String[] args) {
        System.out.println("Welcome to adding positive numbers");
        int[] arr = ArrayUtility.inputArray();
        int totalSum = sum(arr);
        System.out.println("Sum of positive numbers is : "+ totalSum);
    }
        public static int sum(int []arr){
            int sum = 0;
            for( int numArr : arr){
                if(numArr < 0){
                    continue;
                }
                sum += numArr;
            }
            return sum;
     }
}
