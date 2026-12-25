package game;
import java.util.*;
public class Nine9Step_Game {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        int[][] arr = {
            {7, 6, 5},
            {0, 8, 4},
            {1, 2, 3}
        };
        int play1pos=0;
        int play2pos=0;
        int play1;
        int play2;
        while (true) {
        	// Player 1 Input
            System.out.print("Player1 Input: ");
            play1 = sc.nextInt();
            if (play1 < 1 || play1 > 3) {
                System.out.println("Player 1 You Lost!");
            }
            else {
                // Player 1 Position Validation
                if (play1pos + play1 > 8) {
                    System.out.println("Invalid Move");
                }
                else {
                    play1pos = play1pos + play1;
                    if (play1pos == play2pos) {
                        if (play1pos != 0 && play1pos != 4) {
                            play2pos = 0;
                        }
                    }
                }
                // Player 1 Winner Check
                if (play1pos == 8) {
                    System.out.println("Player1 Wins");
                    break;
                }
                // Grid Print After Player 1
                System.out.println("After Player 1 Move:");
                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        if (arr[i][j] == play1pos &&
                            arr[i][j] == play2pos &&
                            (arr[i][j] == 0 || arr[i][j] == 4)) {
                            System.out.print("B  ");
                        }
                        else if (arr[i][j] == play1pos) {
                            System.out.print("P1 ");
                        }
                        else if (arr[i][j] == play2pos) {
                            System.out.print("P2 ");
                        }
                        else {
                            System.out.print(arr[i][j] + "  ");
                        }
                    }
                    System.out.println();
                }
            }
            // Player 2 Input
            System.out.print("Player2 Input: ");
            play2 = sc.nextInt();
            if (play2 < 1 || play2 > 3) {
                System.out.println("Player 2 You Lost!");
            }
            else {
                // Player 2 Position Validation
                if (play2pos + play2 > 8) {
                    System.out.println("Invalid Move");
                }
                else {
                    play2pos = play2pos + play2;

                    if (play1pos == play2pos) {
                        if (play2pos != 0 && play2pos != 4) {
                            play1pos = 0;
                        }
                    }
                }
                // Player 2 Winner Check
                if (play2pos == 8) {
                    System.out.println("Player2 Wins");
                    break;
                }
                // Grid Print After Player 2
                System.out.println("After Player 2 Move:");
                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {

                        if (arr[i][j] == play1pos &&
                            arr[i][j] == play2pos &&
                            (arr[i][j] == 0 || arr[i][j] == 4)) {
                            System.out.print("B  ");
                        }
                        else if (arr[i][j] == play1pos) {
                            System.out.print("P1 ");
                        }
                        else if (arr[i][j] == play2pos) {
                            System.out.print("P2 ");
                        }
                        else {
                            System.out.print(arr[i][j] + "  ");
                        }
                    }
                    System.out.println();
                }
            }
        }
       sc.close();
    }
}
