package entities;

public class LogicVariable {
    private final char symbol;
    public boolean value;
    private final int id;
    private static int totalVariables = 0;
    
    public LogicVariable(char symbol) {
        this.symbol = symbol;
        id = totalVariables;
        totalVariables++;
    }

    public char getSymbol() {
        return symbol;
    }
    
    public int getId(){
        return id;
    }
}
