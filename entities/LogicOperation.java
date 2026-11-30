package entities;

public abstract class LogicOperation {
    protected String symbol;
   
    public abstract boolean calculate(boolean v1, boolean v2);
    
    public String getSymbol(){
        return symbol;
    }
}
