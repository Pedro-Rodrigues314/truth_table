package operational;

import entities.And;
import entities.BiImplication;
import entities.Implication;
import entities.LogicOperation;
import entities.LogicVariable;
import entities.Or;
import entities.Xor;
import java.util.ArrayList;
import java.util.Deque;
import java.util.ArrayDeque;

//classe que quarda operacoes relacionadas à expressões logicas
public class LogicExpression {
    
    private static final LogicOperation[] operators = {
            new And(),
            new Or(),
            new Xor(),
            new Implication(),
            new BiImplication()
    };
    
    //funcao que pega um simbolo e retorna uma operação
    public static LogicOperation evaluateSymbol(String symbol){
        for(LogicOperation op : operators){
            if(symbol.equals(op.getSymbol())) return op;
        }
        
        return null;
    }
    
    //funcao que pega uma expressao logica e retorna o valor logico dela
    //Ele recebe a expressao como uma string, nela as variaveis nao sao representadas
    //pelo nome (symbol), e sim pelo id em formato de string.
    //essa função assume que expressão que irá ser passada a ela está corretamente informada
    public static boolean evaluateExpression(String expression, ArrayList<LogicVariable> var) {
        ArrayList<LogicVariable> variables = new ArrayList<>(var);
        expression = simplifyParentheses(expression, variables);
        
        Deque<Boolean> values = new ArrayDeque<>();
        LogicOperation op = null;
        
        for(int i = 0; i < expression.length(); i++){
            if(op == null){
                if(values.isEmpty()){
                    i = addValue(i, values, expression, variables);
                }
                else {
                    op = addOperation(i, expression, variables);
                    
                    i += op.getSymbol().length()-1;
                }
            }
            else {
                i = addValue(i, values, expression, variables);
                
                boolean v2 = values.pop();
                
                boolean v1 = values.pop();
                
                values.push(op.calculate(v1, v2));
                
                op = null;
            }
        }
        
        return values.pop();
    }
    
    //pega uma expressao e simplifica(tira) os parenteses.
    public static String simplifyParentheses(String expression, ArrayList<LogicVariable> variables){
        
        for(int i = 0; i < expression.length(); i++){
            if(expression.charAt(i) == '('){
                
                String subExpression1 = "";
                
                if(i > 0){
                    subExpression1 = expression.substring(0, i);
                }
                
                String subExpression2 = "";
                Deque<Character> parentheses = new ArrayDeque<>();
                parentheses.push(expression.charAt(i));
                i++;
                
                while(true){
                    if(expression.charAt(i) == ')'){
                        parentheses.pop();
                    }
                    else if(expression.charAt(i) == '('){
                        parentheses.push(expression.charAt(i));
                    }
                    
                    if(parentheses.isEmpty()){
                        break;
                    }
                    
                    subExpression2 += expression.charAt(i);
                    
                    i++;
                }
                
                LogicVariable sub = new LogicVariable('s');
                
                sub.value = evaluateExpression(subExpression2, variables);
                
                subExpression2 = String.valueOf(sub.getId());
                
                variables.add(sub);
                
                String subExpression3 = "";
                
                if(i < expression.length()-1){
                    subExpression3 = expression.substring(i+1);
                }
                
                expression = subExpression1 + subExpression2 + subExpression3;
                i = subExpression1.length() + subExpression2.length() - 1;
            }
        }
        
        return expression;
    }
    
    //adiciona valor booleano em values
    public static int addValue(int i, Deque<Boolean> values, String expression, ArrayList<LogicVariable> variables){
        
        boolean negated = false;
        if(expression.charAt(i) == '~'){ 
            negated = true;
            i++;
        }
                    
        String logVar = "";
                    
        while(Character.isDigit(expression.charAt(i))){
            logVar += expression.charAt(i);
            i++;
            
            if(i == expression.length()) break;
        }
                    
        i--;
                    
        int id = Integer.parseInt(logVar);
                    
        for(var v: variables){
            if(v.getId() == id){
                boolean logVar2 = v.value;
                            
                if(negated) logVar2 = !logVar2;
                            
                values.push(logVar2);
                            
                break;
            }
        }
        
        return i;
    }
    
    //atribui uma operacao à variável op
    public static LogicOperation addOperation(int i, String expression, ArrayList<LogicVariable> variables){
        LogicOperation op;
        
        String logVar = "";
                    
        while(!Character.isDigit(expression.charAt(i)) && expression.charAt(i) != '(' && expression.charAt(i) != '~'){
            logVar += expression.charAt(i);
            i++;
        }
                    
        op = evaluateSymbol(logVar);
        
        return op;
    }
}
