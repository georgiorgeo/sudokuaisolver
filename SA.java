public class SA {
    
    private double T0 = 10.0; //arxikh thermokrasia

//ekteleitai o algorithmos tou simulated annealing
    public Result solve(Sudoku startSudoku) {
        Sudoku current = new Sudoku(startSudoku);
        current.randFill(); //dhmiourgeia tyxaias plhrhs katastaseis
        Sudoku bestState = new Sudoku(current);

        int currentCost = current.cost();
        int bestCost = currentCost;
        int N = current.countCells();

        double T = T0;
        int failures = 0;
        int steps = 0;
        System.out.println("Initial cost :" + currentCost);

//synexizei oso den exei vrethei lysh kai den exoun ginei 6N apotyxies
        while (currentCost != 0 && failures < 6 * N) {

            int tries = 2 * N;//ginontai 2N dokimes se kathe thermokrasia

            for (int i = 0; i < tries; i++) {

                if (currentCost == 0 || failures >= 6 * N) {
                    break;
                }
                Sudoku neighbor = current.neighbor();
                int neighborCost = neighbor.cost();
                int diff = neighborCost - currentCost; //ypologismos diafora kostous
                boolean accept = false;

//ama o geitonas exei mikrotero kostos ton dexetai panta
                if (diff < 0) { 
                    accept = true;
                } 
//alliws eksartatai apo thn diafora kai thn thermokrasia
                else {
                    double p = 1.0 / (1.0 + Math.exp((double) diff / T));
                    double r = Math.random();

                    if (r < p) {
                        accept = true;
                    }
                }
                steps++;

                if (accept == true) {
                    current = neighbor;
                    currentCost = neighborCost;
                    failures = 0;

                    if (currentCost < bestCost) {
                        bestState = new Sudoku(current);
                        bestCost = currentCost;
                    }
                } 
                else {
                    failures++;
                }
            }

//meta tis 2N dokimes meiwnetai h thermokrasia 
            if (currentCost != 0 && failures < 6 * N) {
                T = 0.999 * T;
                System.out.printf("Temperature = %.5f, cost = %d%n", T, currentCost);
            }
        }

        boolean solved = false;
//ama to kalytero kostos ginei 0 shmainei oti eftase se lysi
        if (bestCost == 0) {
            solved = true;
        }
        return new Result(new Sudoku(bestState), solved, steps, bestCost, T);
    }
}