/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dicegame;

import java.util.PrimitiveIterator;
import java.util.Scanner;

/**
 *
 * @author brigh
 */
public class DiceGame {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        // Array to hold the players in the game
        String[] players = {"Player 1", "Player 2", "Player 3"};

        // The titles of the columns
        int[] rounds = {2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12};

        // Holds the scores of each round at a specific index
        int[][] scores = new int[players.length][rounds.length + 1]; // Plus 1 for the Scores column

        // Loop through the rounds first because each player needs to roll the dice per round
        for (int round = 0; round < rounds.length; round++) {
            // Display the round the game is in
            System.out.println("---------------------------");
            System.out.printf("         Round %d\n", round + 1);
            System.out.println("---------------------------\n");

            // Array used to confirm if a column is already taken or not
            boolean[] columns = new boolean[13];

            // Loop through the players
            for (int i = 0; i < players.length; i++) {
                //If we are in round 1 then all users should have different columns at first
                if (round == 0) {
                    // Player that is throwing the dice
                    System.out.println(players[i] + " to throw");

                    // Ask for user input
                    Scanner input = new Scanner(System.in);
                    System.out.println("Enter 't' to take your throw: ");
                    String letter = input.nextLine();

                    while (true) { //Infinite loop that we can break from using different commands
                        //If user enter 't' or if not then display the message
                        if (Character.toLowerCase(letter.charAt(0)) != 't') {
                            System.out.println("You enter the wrong letter. Try again");
                            letter = input.nextLine();
                        } else {
                            // Sve random values generated in variables (1 - 6)
                            int firstRoll = (int) (Math.random() * 6) + 1;
                            int secondRoll = (int) (Math.random() * 6) + 1;

                            // Display to the user the numbers generated
                            System.out.printf("First roll: [%d], Second roll: [%d]\n", firstRoll, secondRoll);

                            // Total from the rolls
                            int total = firstRoll + secondRoll;

                            // Display the total
                            System.out.println(players[i] + " scored " + total);

                            // Repeatedly ask the user for input until they enter the correct one and then break from the loop
                            while (true) {
                                System.out.println("Enter the column in which you wish to insert your score "
                                        + "(2 to 12): ");
                                int column = input.nextInt();
                                /*
                                Minus 2 from the entered column so as to enter it in the correct column
                                If not it will enter the total at scores[i][column + 2]
                                 */
                                int index = column - 2;

                                /*
                                If the index(from the user input) in the columns array is empty
                                then put boolean value true in it, if not display the message to the user
                                 */
                                if (columns[column]) { // If it has a value true in it
                                    System.out.println("The column you entered is already taken for the first round. Try again");
                                } else {
                                    columns[column] = true; // Fill the value in the columns array with boolean true
                                    scores[i][index] = total; // Enter the total in the column selected - 2
                                    characterInput(scores, rounds); // Call the function to put a sentinel value -1
                                    totalScore(rounds, players, scores);
                                    table(rounds, players, scores); // Print the table
                                    System.out.println();
                                    break; //Exit the loop if the user enter a column that isn't already taken
                                }
                            }
                            break;
                        }
                    }

                } // Repeat the same for the next rounds but user can freely choose the columns this time
                else {
                    // Player that is throwing the dice
                    System.out.println(players[i] + " to throw");

                    // Ask for user input
                    Scanner input = new Scanner(System.in);
                    System.out.println("Enter 't' to take your throw: ");
                    String letter = input.nextLine();

                    while (true) {//Infinite loop that we can break from using different commands
                        //If user enter 't' or if not then display the message
                        if (Character.toLowerCase(letter.charAt(0)) != 't') {
                            System.out.println("You enter the wrong letter. Try again");
                            letter = input.nextLine();
                        } else {
                            // Sve random values generated in variables (1 - 6)
                            int firstRoll = (int) (Math.random() * 6) + 1;
                            int secondRoll = (int) (Math.random() * 6) + 1;

                            // Display to the user the numbers generated
                            System.out.printf("First roll: [%d], Second roll: [%d]\n", firstRoll, secondRoll);

                            // Total from the rolls
                            int total = firstRoll + secondRoll;

                            // Display the total
                            System.out.println(players[i] + " scored " + total);

                            // Repeatedly ask the user for input until they enter the correct one and then break from the loop
                            while (true) {//Infinite loop that we can break from using different commands
                                System.out.println("Enter the column in which you wish to insert your score "
                                        + "(2 to 12): ");
                                int column = input.nextInt(); // User's input
                                
                                /*
                                Minus 2 from the entered column so as to enter it in the correct column
                                If not it will enter the total at scores[i][column + 2]
                                 */
                                int index = column - 2;

                                // If column is >= 2 and <= 12 and the index in scores is empty 
                                if (column >= 2 && column <= 12 && scores[i][index] == 0) {
                                    scores[i][index] = total; //Enter total in that index
                                    characterInput(scores, rounds);// Call the function to put a sentinel value -1
                                    totalScore(rounds, players, scores);
                                    table(rounds, players, scores);// Print the table
                                    System.out.println();
                                    break;
                                } else { // If the index in scores is not empty display this
                                    System.out.println("The column is invalid or is already filled. Try again!!!");
                                }
                            }
                            break;
                        }
                    }
                }
            }
            System.out.println("Results after round " + (round + 1) + ": ");
            checkColumnWon(rounds, players, scores);
            System.out.println();
            System.out.println("---------------------------------");
            System.out.println("         End of Round " + (round + 1));
            System.out.println("---------------------------------");
            totalScore(rounds, players, scores); // Calculate the total after each round
        }
        System.out.println();
        System.out.println("Final Scores:");
        System.out.println();
        table(rounds, players, scores); // Print table
        System.out.println();
        personWon(rounds, players, scores); // Display who won
        System.out.println();
    }

    /*
    Function to display the table it accept 3 arguments: rounds, players and scores
     */
    public static void table(int[] rounds, String[] players, int[][] scores) {
        // Top line above the players column
        System.out.print("--------");
        for (int i = 0; i < rounds.length; i++) {
            System.out.print("-----"); // Above each round add these lines
        }
        System.out.println("------------------------------------");

        // Rounds header row
        System.out.printf("| %-8s", ""); // Empty space above the players column
        for (int i = 0; i < rounds.length; i++) {
            System.out.printf(" | %-4d", rounds[i]); // Each round value
        }
        System.out.printf("| %-8s |\n", "Score"); // Scores column at the end

        // Line below the rounds header
        System.out.print("--------");// 
        for (int i = 0; i < rounds.length; i++) {
            System.out.print("-----"); // Below each round add these lines
        }
        System.out.println("------------------------------------");

        // Players and their scores
        // Loop through the players array
        for (int i = 0; i < players.length; i++) {
            System.out.printf("| %-8s", players[i]); // Display their names in the column
            for (int j = 0; j < rounds.length; j++) { // Loop through each round
                if (scores[i][j] == 0) { // If there's no value at that index 
                    System.out.printf(" | %-4s", ""); // Put an empty string
                } else if (scores[i][j] == -1) { // Else if there's a sentinel value -1  put a star (For values less than the highest score in the column
                    System.out.printf(" | %-4s", "*");
                } else { // Else just display the value as it is
                    System.out.printf(" | %-4d", scores[i][j]);
                }
            }
            System.out.printf("| %-8d |\n", scores[i][rounds.length]); // Values of the score column

            // Line separating each row
            System.out.print("--------");
            for (int k = 0; k < rounds.length; k++) {
                System.out.print("-----");
            }
            System.out.println("------------------------------------");
        }

    }

    /* Function to calculate the total score in the Score column
    Takes 3 arguments...rounds(columns), players(rows), scores the table 2d array
    */
    public static void totalScore(int[] rounds, String[] players, int[][] scores) {
        // Set 0 for all the players in the 'Score' column first 
        // If not it will keep adding to the current value in that index after every call
        for (int i = 0; i < scores.length; i++) {
            scores[i][rounds.length] = 0; //'Scores' column
        }

        // Loop through each column finding the highest score in that column
        for (int i = 0; i < rounds.length; i++) { // Loop through the columns
            int highestScore = 0;
            int playerIndex = -1; // -1 is not an index...if 0 is used the program will always give players[0] points 
            boolean isColumnPlayed = true; // Is column fully played

            // Check if all players have entered a value in this column
            for (int j = 0; j < scores.length; j++) { // Loop through the players row
                if (scores[j][i] == 0) { //If in a column there's a cell with no value
                    isColumnPlayed = false; // Assign isColumnPlayed to false  
                    break; // Exit the loop
                }
            }
            if (!isColumnPlayed) { // If isColumnPlayed is false
                continue; // Skip columns that have not been fully played yet
            }

            // Find the highest score in the column
            for (int j = 0; j < scores.length; j++) {
                if (scores[j][i] > highestScore) {
                    highestScore = scores[j][i];
                }
            }

            int highestCount = 0;

            // Find the player who scored the highest and increment the number of
            //players who have the highest total
            for (int j = 0; j < scores.length; j++) {
                if (scores[j][i] == highestScore && highestScore != 0) {
                    playerIndex = j; //Their index
                    highestCount++;
                }
            }

            // Add the column's value to the score total at that row
            if (highestCount == 1) { // If the number of players with the highest score is 1
                scores[playerIndex][rounds.length] += rounds[i]; // Add the column header to the the score column
            }
        }
        System.out.println();
    }

    /*
    Function that puts "*" to the cells that are less than the current highest score in the column
    Takes scores the table which is a 2d array and rounds(rows)
    */
    public static void characterInput(int[][] scores, int[] rounds) {
        // Loop through each column finding the highest score in that column
        for (int i = 0; i < rounds.length; i++) {
            int highestScore = 0;

            // Find the highest value first 
            for (int j = 0; j < scores.length; j++) {
                if (scores[j][i] > highestScore) {
                    highestScore = scores[j][i];
                }
            }

            // Loop through the rows again to see which ones are lower the highestScore
            for (int j = 0; j < scores.length; j++) {
                if (scores[j][i] < highestScore && scores[j][i] != 0 && scores[j][i] != -1) {
                    // Assign -1 to the index and then when the program prints the table it will put * in that index (Sentinel value)
                    scores[j][i] = -1;
                }
            }
        }
    }
    
    /* Function to display which players won which columns 
    Takes 3 arguments...rounds(columns), players(rows), scores the table
    */
    public static void checkColumnWon(int[] rounds, String[] players, int[][] scores){
        for(int i = 0; i < rounds.length; i++){
            int highestScore = 0;
            int playerIndex = -1; // -1 is not an index...if 0 is used the program will always give players[0] points 
            boolean isColumnPlayed = true;
            
            // Check if all players have entered a value in this column
            for (int j = 0; j < scores.length; j++) { // Loop through the players row
                if (scores[j][i] == 0) { //If in a column there's a cell with no value
                    isColumnPlayed = false; // Assign isColumnPlayed to false  
                    break; // Exit the loop
                }
            }
            if (!isColumnPlayed) { // If isColumnPlayed is false
                continue; // Skip columns that have not been fully played yet
            }
            
            // Find the highest score in the column
            for(int j = 0; j < scores.length; j++){
                if(scores[j][i] > highestScore){
                    highestScore = scores[j][i];
                }
            }
            
            int highestCount = 0; // Saves the number of players with the same highest score
            
            // Find the index of players with highest score
            for(int j = 0; j < scores.length; j++){
                if (scores[j][i] == highestScore && highestScore != 0) {
                    playerIndex = j; //Their index
                    highestCount++;
                }
            }
            
            if(highestCount == 1){
                // Display who won the column and the points they get
                System.out.println(players[playerIndex] + " has won column "
                        + rounds[i] + " and gets " + rounds[i]);
            }
            else{
                // If the count of players with highestScore is > 2 then display a tie
                System.out.println("Column " + rounds[i] + " is a tie. No points"
                        + " for this column");
            }  
        }   
    }

    /* Function to display which players won the game
    Takes 3 arguments...rounds(columns), players(rows), scores the table
    */
    public static void personWon(int[] rounds, String[] players, int[][] scores) {
        int highestScore = 0;
        int highestCount = 0;
        String[] winners = new String[3];
        int index = 0;

        // Find the highest score and the player with the highest score
        for (int i = 0; i < players.length; i++) {
            if (scores[i][rounds.length] > highestScore) {
                highestScore = scores[i][rounds.length];
            }
        }

        // Find the number of people with highest score
        for (int i = 0; i < players.length; i++) {
            if (scores[i][rounds.length] == highestScore) {
                highestCount++;
            }
        }
        
        // Add the players with the highest score in the winners array
        for(int i = 0; i < players.length; i++){
            if(scores[i][rounds.length] == highestScore){
                winners[index] = players[i];
                index++;
            }
        }
        
        System.out.println("The game is now complete");

        // If the number of players with highest score is: 
        if (highestCount == 1) {
            System.out.println(winners[0] + " has won the game by " + highestScore + " points.");
        } 
        else if (highestCount == 2) {
            System.out.println("The game is a tie with 2 players, " + winners[0] 
                    + " and " + winners[1] + " having " +  highestScore);
        } 
        else {
            System.out.println("The game is a tie with 3 players, " + winners[0] 
                    + ", " + winners[1] + " and " + winners[2] + " having " +  highestScore);
        }

    }
    
    
}
