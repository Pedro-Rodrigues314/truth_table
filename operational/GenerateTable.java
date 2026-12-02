package operational;

import java.util.ArrayList;
import entities.LogicVariable;

public class GenerateTable {
    
    public static ArrayList<String> table = new ArrayList<>();
    
    public static void generateTable(String expression, ArrayList<LogicVariable> variables){
        int lines = (int) Math.pow(2, variables.size());
       
        int i = 0;
        
        while(atualizeValues(variables, i, lines)){
            String line = constructLine(variables, expression);
            table.add(line);
            i++;
        }
    }
    
    
    public static boolean atualizeValues(ArrayList<LogicVariable> variables, int i, int qtLines){
        if(i == qtLines) return false;
        
        String binary = Integer.toBinaryString(i);
        
        binary = formatBinary(binary, variables.size());
        
        for(int j = 0; j < variables.size(); j++){
            variables.get(j).value = ('1' == binary.charAt(j)) ? true : false;
            System.out.println(variables.get(j).getSymbol() + " : " + variables.get(j).value);
        }
        
        return true;
    }
    
    public static String formatBinary(String binary, int digits){
        
        int extraZeros = digits - binary.length();
        
        String finalBinary = "";
        
        for(int i = 1; i <= extraZeros; i++) finalBinary += '0';
        
        finalBinary += binary;
        
        return finalBinary;
    }
    
    public static String constructLine(ArrayList<LogicVariable> variables, String expression){
        String result = "";
        
        for(int i = 0; i < variables.size(); i++){
            result += booleanToChar(variables.get(i).value) + ",";
        }
        
        boolean valueExp = LogicExpression.evaluateExpression(expression, variables);
        result += booleanToChar(valueExp);
        
        return result;
    }
    
    public static char booleanToChar(boolean b){
        return b ? 'V' : 'F';
    }
}
