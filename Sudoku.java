import java.util.Random;

public class Sudoku {

    static Random rand = new Random();
    boolean[][] fixed;//statheres times apo arxika dedomena
    int[][] board;

    public Sudoku(int[][] startingData) {
        fixed = new boolean[9][9];
        board = new int[9][9];
        

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                fixed[i][j] = (startingData[i][j] != 0);
                board[i][j] = startingData[i][j];
            }
        }
    }

//dhmiourgia copy sudoku
    public Sudoku(Sudoku other) {
        fixed = new boolean[9][9];
        board = new int[9][9];

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                fixed[i][j] = other.fixed[i][j];
                board[i][j] = other.board[i][j];
            }
        }
    }

// elegxos orthothtas arxikou sudoku
    public boolean valid() {
        for (int i = 0; i < 9; i++) {
            boolean[] used = new boolean[10];
            for (int j = 0; j < 9; j++) {
                int x = board[i][j];
                if (x < 0 || x > 9) {
                    return false;
                }
                if (x != 0) {
                    if (used[x] == true) {
                        return false;
                    }
                    used[x] = true;
                }
            }
        }

        for (int j = 0; j < 9; j++) {
            boolean[] used = new boolean[10];
            for (int i = 0; i < 9; i++) {
                int x = board[i][j];
                if (x != 0) {
                    if (used[x] == true) {
                        return false;
                    }
                    used[x] = true;
                }
            }
        }

        for (int row = 0; row < 9; row += 3) {
            for (int col = 0; col < 9; col += 3) {
                boolean[] used = new boolean[10];
                for (int i = row; i < row + 3; i++) {
                    for (int j = col; j < col + 3;j++) {
                        int x = board[i][j];
                        if (x != 0) {
                            if (used[x] == true) {
                                return false;
                            }
                            used[x] = true;
                        }
                    }
                }
            }
        }

        return true;
    }

//dhmiourgeia geitonikwn katastasewn me antallagh dyo timwn mesa sto idio box
    public Sudoku neighbor() {
    Sudoku neighbor = new Sudoku(this);

    while (true) {
        int x1 = rand.nextInt(9);
        int y1 = rand.nextInt(9);

        if (neighbor.fixed[x1][y1]) {
            continue;
        }
        int row = (x1 / 3) * 3;
        int col = (y1 / 3) * 3;
        int x2 = row + rand.nextInt(3);
        int y2 = col + rand.nextInt(3);

        if (neighbor.fixed[x2][y2]) {
            continue;
        }
        if (x1 == x2 && y1 == y2) {
            continue;
        }
        int temp = neighbor.board[x1][y1];
        neighbor.board[x1][y1] = neighbor.board[x2][y2];
        neighbor.board[x2][y2] = temp;

        return neighbor;
    }
}

//tyxaia symplhrwsei mh statherwn timwn me periorismo na mhn yparxei epanalipsei timwn sto idio box
    public void randFill() {
        for (int row = 0; row < 9; row += 3) {
            for (int col = 0; col < 9; col += 3) {

                boolean[] used = new boolean[10];

                for (int i = row; i < row + 3; i++) {
                    for (int j = col; j < col + 3; j++) {
                        if (board[i][j] != 0) {
                            used[board[i][j]] = true;
                        }
                    }
                }

                for (int i = row; i < row + 3; i++) {
                    for (int j = col; j < col + 3; j++) {
                        if (fixed[i][j] == false) {
                            int x = rand.nextInt(9) + 1;

                            while (used[x] == true) {
                                x = rand.nextInt(9) + 1;
                            }

                            board[i][j] = x;
                            used[x] = true;
                        }
                    }
                }
            }
        }
    }

//metrhsh mh statherwn kelliwn sto board 
    public int countCells() {
        int count = 0;

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (fixed[i][j] == false) {
                    count++;
                }
            }
        }

        return count;
    }
    
//ypologismos kostous me elegxo epanalipsewn timwn se grammes kai sthles
    public int cost() {
        int cost = 0;

        for (int i = 0; i < 9; i++) {
            int[] count = new int[10];
            for (int j = 0; j < 9; j++) {
                count[board[i][j]]++;
            }
            for (int num = 1; num <= 9; num++) {
                if (count[num] > 1) {
                    cost += count[num] - 1;
                }
            }
        }

        for (int j = 0; j < 9; j++) {
            int[] count = new int[10];
            for (int i = 0; i < 9; i++) {
                count[board[i][j]]++;
            }
            for (int num = 1; num <= 9; num++) {
                if (count[num] > 1) {
                    cost += count[num] - 1;
                }
            }
        }
        return cost;
    }


    public void print() {
        for (int i = 0; i < 9; i++) {
            if (i == 3 || i == 6) {
                System.out.println();
            }

            for (int j = 0; j < 9; j++) {
                if (j == 3 || j == 6) {
                    System.out.print(" ");
                }
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
}