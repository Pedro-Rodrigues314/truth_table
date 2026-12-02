package execution;

import entities.LogicVariable;
import operational.GenerateTable;
import java.util.ArrayList;

public class Exec {

    public static void main(String[] args) {
        ArrayList<LogicVariable> variables = new ArrayList<>();
        
        variables.add(new LogicVariable('p'));
        variables.add(new LogicVariable('q'));
        
        String expression = "~(0V1)->~1";
        
        GenerateTable.generateTable(expression, variables);
        
        System.out.println("p,q,~(pVq)->~q");
        
        for(String l : GenerateTable.table){
            System.out.println(l);
        }
    }
}
