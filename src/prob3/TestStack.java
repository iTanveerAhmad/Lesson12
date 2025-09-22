package prob3;

import java.util.logging.Logger;

public class TestStack {


    public static void main(String[] args) throws StackOverflowException, StackUnderflowException, NullPointerExceptionClass {
        MyStack stack = new MyStack(3);

        try{
            // Basic operations (these will break when you add checks—students will add try/catch later)
            System.out.println("Push 10, 20, 30");
            stack.push(10);
            stack.push(20);
            stack.push(30);
            System.out.println("Stack: " + stack);

            System.out.println("Peek: " + stack.peek());
            System.out.println("Pop: " + stack.pop());
            System.out.println("After pop, peek: " + stack.peek());
            System.out.println("Stack: " + stack);

            // Uncomment later when exceptions are implemented
             stack.push(40);
        } catch (StackOverflowException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("\nStack now: " + stack);

         // should cause overflow
        try{
         stack.push(null);          // should cause null not allowed
        } catch (NullPointerExceptionClass e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("\nStack now: " + stack);

        try{
            stack.pop();
            stack.pop();  // empty now
            stack.pop();               // should cause underflow
        } catch (StackUnderflowException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("\nStack now: " + stack);

        try{
            stack.peek();              // should cause underflow
        } catch (StackUnderflowException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n\u2705Final Stack now: " + stack);
    }
}
