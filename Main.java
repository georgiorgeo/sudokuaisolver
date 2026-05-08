import java.util.Scanner;
import java.util.Random;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static Random rand = new Random();
    public static void main(String[] args) {
        
        int[][] board;
        board = readKeyboard();
        Sudoku s = new Sudoku(board);

        if (s.valid() == false) {
            System.out.println("wrong input");
            return;
        }

        System.out.println("Choose difficulty:");
        System.out.println("1. Easy");
        System.out.println("2. Medium");
        System.out.println("3. Hard");

        int difficulty = sc.nextInt();
        int remove;
// epilogh dyskolias analoga me tis times pou tha afairethoun
        if (difficulty == 1) {
            remove = 35;
        } else if (difficulty == 2) {
            remove = 45;
        } else if (difficulty == 3) {
            remove = 55;
        } else {
            System.out.println("wrong difficulty.");
            return;
        }

        SA solve = new SA();
        Result bestResult = null; 
        int solved = 0;
// dokimh 10 peiramatwn
        for (int i = 1; i <= 10; i++) {

            int[][] state = randomState(board, remove);
            Sudoku randBoard = new Sudoku(state);

            System.out.println("==================================");
            Result res = solve.solve(randBoard);

            if (bestResult == null || res.finalCost < bestResult.finalCost) {
                bestResult = res;
            }

            if (res.solved == true) {
                solved++;
                System.out.println("solution found");
            }
                
            else {
                 System.out.println("no solution found");
            }

            System.out.println("final cost :" + res.finalCost);
            System.out.println("steps :" + res.steps);
            System.out.printf("final temperature : %.5f%n", res.finalTemp);
            System.out.println("starting state :");
            randBoard.print();
            System.out.println("best state :");
            res.bestState.print();
        }

        double solvedPercent = solved * 100.0 / 10.0;

         System.out.println("==================================");
        System.out.println("success rate: " + solvedPercent + "%");
        System.out.println("best final cost: " + bestResult.finalCost);
        System.out.println("best state:");
        bestResult.bestState.print();
    }
// dimiourgei tyxaia arxikh katastash apo gemato sudoku
    public static int[][] randomState(int[][] board, int remove) {
    int[][] sudoku = new int[9][9];

    for (int i = 0; i < 9; i++) {
        for (int j = 0; j < 9; j++) {
            sudoku[i][j] = board[i][j];
        }
    }

    int removed = 0;

    while (removed < remove) {
        int row = rand.nextInt(9);
        int col = rand.nextInt(9);

        if (sudoku[row][col] != 0) {
            sudoku[row][col] = 0;
            removed++;
        }
    }

    return sudoku;
    }
// diavasma apo to plhktrologio
    public static int[][] readKeyboard() {
        int[][] grid = new int[9][9];

        System.out.println("Give full sudoku puzzle :");

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (sc.hasNextInt() == false) {
                    System.out.println("missing numbers");
                    break;
                }
                grid[i][j] = sc.nextInt();
            }
        }

        return grid;
    }
}
