package stackHandler;


import umg.edu.gt.data_structure.stack.impl.SymbolValidator;
import umg.edu.gt.data_structure.stack.manual.StackLinked;


public class Main {

    public static void main(String[] args) {

    	StackLinked<Character> stack = new StackLinked<>();

        stack.push('A');
        stack.push('B');
        stack.push('C');

        System.out.println("Size: " + stack.size());
        System.out.println("Peek: " + stack.peek());
        System.out.println("Pop: " + stack.pop());
        System.out.println("Size: " + stack.getCount());

        SymbolValidator validator = new SymbolValidator();

        System.out.println(validator.isBalanced("(a+b)*[c-d]")); // true
        System.out.println(validator.isBalanced("([)]")); // false
    }
}

