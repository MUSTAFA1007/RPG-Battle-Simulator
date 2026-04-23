import java.util.Random;
import java.util.Scanner;

public class TheMainGame {
    public static void main(String[] args){

        int PlayerHp = 100;
        int BossHp = 100;
        int Potions = 3;
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("******************************");
        System.out.println("* Welcome to Little RPG Game *");
        System.out.println("******************************");

        System.out.println("To enter the Boss Fight Press(E): ");
        String enterTheGame = scanner.nextLine().toUpperCase();

        if (enterTheGame.equals("E")) {
            System.out.println("\n--- The Battle Begins! ---");

            while(PlayerHp > 0 && BossHp> 0){
                System.out.println("\n----------------------------");
                System.out.println("Your HP: " + PlayerHp + " | Boss HP: " + BossHp);
                System.out.println("Potions left: " + Potions);
                System.out.println("Choose your move: (1) Attack (2) Heal");
                System.out.print("> ");

                int choice =scanner.nextInt();

                if(choice == 1){
                    int damgeDealt = random.nextInt(15)+10;
                    BossHp -=damgeDealt;
                    System.out.println("You hit the Boss for " + damgeDealt + " damage!");
                }
                else if (choice ==2) {
                    if(Potions >0){
                        int healAmount = 20;
                        PlayerHp +=healAmount;
                        Potions--;
                        System.out.println("You used a potion! Restored " + healAmount + " HP.");
                    }
                    else {
                        System.out.println("No potions left! You wasted your turn looking in your bag GG.");
                    }
                }

                if (BossHp <=0){
                    System.out.println("\nVICTORY! The Boss has been defeated!");
                    break;
                }
                int BossDamge = random.nextInt(15)+10;
                PlayerHp-= BossDamge;
                System.out.println("The Boss attacks you for " + BossDamge + " damage!");

                if(PlayerHp <=0){
                    System.out.println("\nYOU DIED... The Boss stands victorious.");

                }
            }
        }

        else{
            System.out.println("Maybe next time, traveler.");
        }

        System.out.println("Game Over.");
        scanner.close();
    }

}
