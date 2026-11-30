package entities;

public class BiImplication extends LogicOperation {

    public BiImplication() {
        symbol = "<->";
    }

    @Override
    public boolean calculate(boolean v1, boolean v2) {
        return v1 == v2; 
    }
}
