class Pattern {
    public static void main(String[] args){
        firstPattern();
    }
    public static void firstPattern(){
        int i = 0;
        while(i < 5){
            System.out.print("*");
            int j= 0;
            while(j < i){
                System.out.print(" *");
                j++;
            }
            i++;
            System.out.println();
        }
    }
}
