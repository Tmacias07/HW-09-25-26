package pack;
import java.util.Scanner;

public class Driver2 {

	public static void main(String[] args) {
		System.out.println("Enter your name: ");		
		
		int[] playerInts = new int[5];
		whoNextGame2 game = new whoNextGame2();
		Scanner playerInput  = new Scanner(System.in);
		String playerName = playerInput.nextLine();

		System.out.println("Game: Who's Next \n"
				+ "\n"
				+ "Objective: Identify the Sequence of 5 numbers between 1 and 5 using the fewest turns. If you wish to quit guessing and give up, enter a ZERO for one of your guesses and the game will display the solution and quit. \n"
				+ "\n"
				+ "Letters, numbers not 1-5, and repeated numbers will cause the guess to be redone. Also any more than 5 inputs will be ignored"
				+ "\n"
				+ " GOOD LUCK!!!"
				+ "\n input name here:");
		
		int current = -1;
		boolean dup = false;
		boolean numOnly = true;
		boolean inRange = true;
		while(current != 0) {
			dup = false;
			numOnly = true;
			inRange = true;
			
			System.out.println("== Turn " + (game.guesses + 1) + " == Number Sequence: ");
			for(int i = 0; i < playerInts.length;i++) {
					
				if(!playerInput.hasNextInt() || playerInput.next() == " ") {
					System.out.println("Letters are not allowed. Enter numbers ONLY!!! >:(");
					numOnly = false;
					i=100;
					continue;
				}
				current = playerInput.nextInt();
				for(int j = 0; j < i; j++) {
					if(playerInts[j] == current) {
						dup =true;
						break;
					}
				}
				if(dup) {
					System.out.println("Dupe number, try again");
					i--;
					break;
				}
				playerInts[i] = current;
				if(current == 0) {
					
					break;
				}
				else if(current > 5 || current < 0){
					System.out.println("A number you entered is not within the range, try again");
					i--;
					inRange = false;
					break;
				}

			}
			

			if(current!= 0 && !dup && numOnly && inRange ) {
			System.out.println("You have " + game.check(playerInts) + " numbers correct");
			game.guesses++;
			}
			if(game.check(playerInts) == 5) {
				break;
			}
			playerInput.nextLine();
			

			
		}
		if(current != 0) {
			System.out.println("You guessed the sequence in " + game.guesses + " turns");
			System.out.println();
			game.newLeaderBoard(playerName);

		}else {
			System.out.println("You gave up! :(");
			game.guesses = Integer.MAX_VALUE;
		}
		game.display();
		
		System.out.println("=== High Scores ===");
		for(int i = 0; i < 5; i++) {
			System.out.println((i+1) + ": " + game.scores[i] + " " + game.names[i]);
		}
		System.out.println("===================");
		playerInput.close();


	}

}