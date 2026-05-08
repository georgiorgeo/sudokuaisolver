public class Result {

    public Sudoku bestState;//kalyteri katastash pou exei brethei
    public boolean solved;//deixnei ama brethike lysh
    public int finalCost;//teliko kostos ths kalyterhs katastaseis 
    public int steps;//arithmos dokimwn
    public double finalTemp;// telikh thermokrasia

    public Result(Sudoku bestState, boolean solved, int steps, int finalCost, double finalTemp) {
        this.bestState = bestState;
        this.solved = solved;
        this.steps = steps;
        this.finalCost = finalCost;
        this.finalTemp = finalTemp;
    }
}

