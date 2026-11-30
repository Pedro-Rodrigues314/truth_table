package entities;

public class Implication extends LogicOperation {

    public Implication() {
        symbol = "->";
    }

    @Override
    public boolean calculate(boolean v1, boolean v2) {
        return !v1 || v2;
    }
    
}
