package pack;

import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class whoNextGame2 {
	int[] gameNums = {1,2,3,4,5};
	int guesses = 0;
	String[] names = new String[5];
	int[] scores = new int[5];
	
	
	
	
	
	public whoNextGame2() {
		for(int i = gameNums.length-1; i >= 0; i--) {
			int randInt = (int)(Math.random()*(i+1));
			int temp = gameNums[randInt];
			gameNums[randInt] = gameNums[i];
			gameNums[i] = temp;

		}
		try {
			File file = new File("highscores.txt");
			Scanner reader = new Scanner(file);
			
			for(int i = 0; i < 5; i++) {
				scores[i] = reader.nextInt();
				names[i] = reader.next();
				
			}
			reader.close();
			
		}catch(Exception e) {
			for(int i = 0; i <  5; i++) {
				scores[i] = Integer.MAX_VALUE;
				names[i] = "---";
			}
		}
	}
	
	public int check(int[] playerArray) {
		int x = 0;
		for(int i = 0; i < playerArray.length; i++) {
			if(playerArray[i] == gameNums[i]) {
				x++;
			}
		}
		return x;
	}
	
	public void display() {
		System.out.println("Game Number Sequence");
		System.out.println("---------------------");
		for(int i = 0; i<gameNums.length;i++) {
			System.out.print("|" +" " + gameNums[i] + " ");
		}
		System.out.println("|");
		System.out.println("---------------------");
	}
	
	public void newLeaderBoard(String name) {
		for(int i = 0; i < 5; i++) {
			if(guesses < scores[i]) {
				for(int j = 4; j > i; j--) {
					scores[j] = scores[j-1];
					names[j] = names[j-1];
				}
				scores[i] = guesses;
				names[i] = name;
				
				System.out.println("New high score position: " + (i+1));
				break;
			}
		}
		
		try { 
			FileWriter writer = new FileWriter("highscores.txt");
			for(int i = 0; i < 5; i++) {
				writer.write(scores[i] + " " + names[i] + "\n" );
			}
			writer.close();
		}catch(Exception e) {
			System.out.println("Could not save high scores.");
		}
	}
	
}