import java.util.Arrays;
import java.util.EmptyStackException;

public class DynamicStack<T> {
    private static final int DEFAULT = 2;
    private int top;
    private T[] stack;

    public DynamicStack() {
        this(DEFAULT);
    }

    public DynamicStack(int initial) {
        top = 0;
        stack = (T[]) new Object[initial];
    }

    // Push method
    public void push(T element) {
        if (size() == stack.length)
            expand();
        stack[top] = element;
        top++;
    }
    private void expand() {
        stack = Arrays.copyOf(stack, stack.length * 2);
    }

    public T pop() throws EmptyStackException {
        if (isempty())
            throw new EmptyStackException();
        top--;
        T out = stack[top];
        stack[top] = null;
        return out;
    }
    public T peek() {
        if (isempty())
            throw new EmptyStackException();
        return stack[top - 1];
    }

    public void display() {
        if (isempty())
            throw new EmptyStackException();
        System.out.println("Stack Elements: ");
        for (int i = 0; i < top; i++)
            System.out.println(stack[i] + " ");
        System.out.println();
    }
    public boolean isempty() {
        return top == 0;
    }
    public int size() {
        return top;
    }
}