/*

WORKFLOW OF PROJECT
1. Input from the user (Rock, Paper, Scissor)
2. Computer choice (randomly not conditionally)
3. Result Decleration

CASES:
1. Rock
Rock - Rock (Tie)
Rock - Paper (Paper Win)
Rock - Scissor (Rock Win)

2. Paper
Paper - Paper (Tie)
Paper - Rock (Paper Win)
Paper - Scissor (Scissor Win)

3. Scissor
Scissor - Scissor (Tie)
Scissor - Paper (Scissor Win)
Scissor - Rock (Rock Win)

"""

*/

import java.util.*;

public class RockPaperScissor {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        String[] itemList = {"rock", "paper", "scissor"};

        while (true) {
            System.out.println("To Play Game Enter Your Choice(rock, paper, scissor) OR To Exit Enter '0'");

            String userChoice = sc.nextLine();
            userChoice = userChoice.toLowerCase();
            String compChoice = itemList[random.nextInt(itemList.length)];
            compChoice = compChoice.toLowerCase();

            if (userChoice.equals("0")) {
                System.out.println("Exited Successfully...");
                break;
            }

            else if(userChoice.equalsIgnoreCase(compChoice)) {
                System.out.println("It's a Draw!");
            }

            else if(userChoice.equals("rock") && compChoice.equals("paper")) {

                System.out.println("Computer Wins!");
            }
            else if(userChoice.equals("paper") && compChoice.equals("scissor")) {

                System.out.println("Computer Wins!");
            }
            else if(userChoice.equals("scissor") && compChoice.equals("rock")) {
                    
                System.out.println("Computer Wins!");
            }
            else if(userChoice.equals("rock") || userChoice.equals("paper") || userChoice.equals("scissor")) {

                System.out.println("You Win!");
            }    
            else{

                System.out.println("Invalid Choice!");
                continue;
            }

            System.out.println("Your Choice = "+userChoice+" Computer Choice = "+compChoice);
        }
        sc.close();
    }
}