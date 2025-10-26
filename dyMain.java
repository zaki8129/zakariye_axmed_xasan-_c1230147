public class dyMain {
    public static void main(String[] args) {
        DynamicStack<String> stack = new DynamicStack<>();

        stack.push("Hello");
        stack.push("World");
        stack.push("Java");
        stack.push("Stack");


        System.out.println("Stack after pushes:");
        stack.display();

        System.out.println("Peek top element: " + stack.peek());

        System.out.println("\nPopping elements:");
        while (!stack.isempty()) {
            System.out.println("Popped: " + stack.pop());
        }

        System.out.println("\nIs stack empty? " + stack.isempty());
    }
}