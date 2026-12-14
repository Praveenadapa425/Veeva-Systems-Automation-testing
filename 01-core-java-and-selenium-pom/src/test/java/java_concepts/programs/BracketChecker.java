package java_concepts.programs;

import java.util.Scanner;
import java.util.Stack;

public class BracketChecker {
    public static void main(String[] args) {

        check("{([])}");
        check("([)]");
        check("(()");
        check("{[]}(");
        check("[");

//        Scanner sc = new Scanner(System.in);
//        String s = sc.next();
//        check(s);

    }
    public static void check(String s){
        Stack<Character> stack = new Stack<>();
        int nestedDepth = 0;
        int i=-1;
        for(char ch : s.toCharArray()){
            i++;
            if(ch == '(' || ch == '{' || ch == '['){
                stack.add(ch);
                nestedDepth = stack.size();
            } else if ((ch == ')' && stack.peek() != '(')
                    || (ch == '}' && stack.peek() != '{')
                    || (ch == ']'  && stack.peek() != '['))
            {
                break;
            }else{
                stack.pop();
            }
        }
        if(stack.isEmpty()){
            System.out.println("Valid  " + nestedDepth);
        }
        else{
            System.out.println("Invalid " + i);
        }


    }
}
