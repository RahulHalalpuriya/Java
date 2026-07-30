import java.util.Scanner;

class GussingGame {

    int random;

    GussingGame(){
        random = (int)Math.ceil(Math.random() * 100);
    }

    /**
     * @param guessNumber the number that player guessed
     * @return
     * - Negative if the guessed number is smaller
     * 0 if the guessed number is correct.
     * + positive if the guessed number is higher.
     */
    int guess(int guessNumber){
        return guessNumber - random;
    }
    public static void main(String []args) {
        Scanner user = new Scanner(System.in);
        GussingGame game = new GussingGame();
        System.out.println("Welcome to the guessing game . Guess the number 1 to 100 ");
        int guess;
        int result;
        do {
            System.out.print("Guess the number : ");
            guess = user.nextInt();
            result = game.guess(guess);
            if(result == 0){
                System.out.println("Congrats, your guess is correct ");
            } else if(result < 0){
                System.out.println("Please, guess higher");
            }else{
                System.out.println("Please, guess lower");
            }
        }while (result != 0);
    }
}
