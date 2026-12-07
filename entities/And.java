package entities;

public class And extends LogicOperation {

    public And() {
        symbol = "Λ";
    }

    @Override
    public boolean calculate(boolean v1, boolean v2) {
        return v1 && v2;
    }
}
