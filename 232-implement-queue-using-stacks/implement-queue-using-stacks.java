
import java.util.ArrayDeque;
import java.util.Deque;

class MyQueue {

    Deque<Integer> addStack = new ArrayDeque<>();
    Deque<Integer> removeStack = new ArrayDeque<>();

    public MyQueue() {

    }

    public void push(int x) {
        addStack.push(x);
    }

    public int pop() {

        if (addStack.isEmpty() && removeStack.isEmpty()) {
            return -1;
        }

        if (removeStack.isEmpty()) {
            while (!addStack.isEmpty()) {
                removeStack.push(addStack.pop());
            }
        }

        return removeStack.pop();
    }

    public int peek() {

        if (addStack.isEmpty() && removeStack.isEmpty()) {
            return -1;
        }

        if (removeStack.isEmpty()) {
            while (!addStack.isEmpty()) {
                removeStack.push(addStack.pop());
            }
        }

        return removeStack.peek();
    }

    public boolean empty() {
        return addStack.isEmpty() && removeStack.isEmpty();
    }
}
