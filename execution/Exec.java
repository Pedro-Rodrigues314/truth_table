package execution;

import entities.LogicVariable;
import entities.LogicExpression;
import java.util.ArrayList;

public class Exec {

    public static void main(String[] args) {
        LogicVariable var1 = new LogicVariable('p');
        
        LogicVariable var2 = new LogicVariable('q');
        
        var1.value = true;
        var2.value = false;
        
        String expression = var1.getId() + "->(~" + var1.getId() + "V" + var2.getId() + ")";
       
        System.out.println(expression);
        
        ArrayList<LogicVariable> variables = new ArrayList<>();
        
        variables.add(var1);
        variables.add(var2);
       
        boolean valor = LogicExpression.evaluateExpression(expression, variables);
       
        System.out.println("p->(~pVq) : " + valor);
    }
}
