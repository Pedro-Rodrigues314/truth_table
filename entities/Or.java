package entities;

public class Or extends LogicOperation {

    public Or() {
        symbol = "V";
    }

    @Override
    public boolean calculate(boolean v1, boolean v2) {
        return v1 || v2;
    }
    
    
}
