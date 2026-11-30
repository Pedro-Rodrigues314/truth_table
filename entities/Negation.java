
package entities;

public class Negation extends LogicOperation {

    public Negation() {
        symbol = "~";
    }
    
    //geralmente operacoes ocorrem entre dois valores
    //entao o calculate do Negation só ignora o segundo valor
    @Override
    public boolean calculate(boolean v1, boolean v2){
        return !v1;
    }
}
