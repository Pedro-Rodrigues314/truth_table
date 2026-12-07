package operational;

import entities.LogicVariable;
import java.util.ArrayList;
import java.util.ArrayDeque;

public class CreateExpression {
    
    private static String expression = "";
    
    private static ArrayList<LogicVariable> variables = new ArrayList<>();
    
    private static ArrayDeque<String> parentheses = new ArrayDeque<>();
    
    public static boolean addVariable(char symbol){
        if(!variableIsInList(symbol)){
            variables.add(new LogicVariable(symbol));
            return true;
        }
        else{
            return false;
        }
    }
    
    public static boolean variableIsInList(char symbol){
        for(LogicVariable v : variables){
            if(symbol == v.getSymbol()) return true;
        }
        
        return false;
    }
    
    public static boolean addItemToExpression(String item){
        if(expression.length() == 0 || lastItemIsOperation() || lastChar() == '('){
            if(item.equals("(") || variableIsInList(item.charAt(0)) || item.equals("~")){
                expression += item;
                if(item.equals("(")) parentheses.push("(");
                return true;
            } 
            else {
                return false;
            }
        }
        else if(lastChar() == '~'){
            if(item.equals("(") || variableIsInList(item.charAt(0))){
                expression += item;
                if(item.equals("(")) parentheses.push("(");
                return true;
            }
            else {
                return false;
            }
        }
        else if(lastChar() == ')'){
            if(LogicExpression.evaluateSymbol(item) != null){ //testa se o item é uma operação
                expression += item;
                return true;
            }
            else {
                return false;
            }
        }
        else if(variableIsInList(lastChar())){ //testa se o ultimo item é uma variável
            if(LogicExpression.evaluateSymbol(item) != null){
                expression += item;
                return true;
            }
            else if(item.equals(")")){
                if(parentheses.isEmpty()) return false;
                expression += item;
                parentheses.pop();
                return true;
            }
            else {
                return false;
            }
        }
        else {
            return false;
        }
    }
    
    public static char lastChar(){
        return expression.charAt(expression.length()-1);
    }
    
    public static boolean lastItemIsOperation(){
        if(expression.length() == 0) return false;
        
        return lastChar() == '>' || lastChar() == 'V' || lastChar() == 'Λ' || lastChar() == '⊕';
    }
    
    public static boolean charIsLetter(char c){
        if((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z')) return true;
        return false;
    }
    
    public static boolean expressionIsCorrect(){
        return variableIsInList(lastChar()) && parentheses.isEmpty();
    }
    
    public static String getExpression(){
        return expression;
    }
}
