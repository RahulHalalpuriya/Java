 class Dice {
    int roll(){
        double random = Math.random() * 6;
        return (int)Math.ceil(random);
    }
    public static void main(String[]args){
        Dice diceNum = new Dice();
        for(int i = 0 ; i < 6 ; i++){
            System.out.println(diceNum.roll());
        }
    }
};

