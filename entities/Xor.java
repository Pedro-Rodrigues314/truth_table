package entities;

public class Xor extends LogicOperation {

    public Xor() {
        symbol = "⊕";
    }

    @Override
    public boolean calculate(boolean v1, boolean v2) {
        return v1 != v2;
    }
    
}
