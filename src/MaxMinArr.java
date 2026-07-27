 class MaxMinArr {
    public static void main(String[]args){
        System.out.println("welcome to max and min !");
        int[] numArr = ArrayUtility.inputArray();
        int minimum = min(numArr);
        int maximum = max(numArr);
        System.out.println("min of the array is : "+minimum);
        System.out.println("min of the array is : "+maximum);
    }
    public static int min (int[]numArr){
        if(numArr.length == 0){
            return Integer.MAX_VALUE;
        }
        int minNum = numArr[0];
        int i = 1;
        while( i < numArr.length){
            if( minNum > numArr[i]){
                minNum = numArr[i];
            }
            i++;
        }
        return minNum;
    }
     public static int max(int[]numArr) {
         int maxNum = Integer.MIN_VALUE;
         int i = 0;
         while (i < numArr.length) {
             if (maxNum < numArr[i]) {
                 maxNum = numArr[i];
             }
             i++;
         }
         return maxNum;
     }
}
