import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NoSuchElementException;

public class QueueUsingStacks {
    private final Deque<Integer> input = new ArrayDeque<>();
    private final Deque<Integer> output = new ArrayDeque<>();

    public void offer(int value) { input.push(value); }

    public int poll() {
        moveIfNeeded();
        if (output.isEmpty()) throw new NoSuchElementException("Queue is empty");
        return output.pop();
    }

    private void moveIfNeeded() {
        if (output.isEmpty()) while (!input.isEmpty()) output.push(input.pop());
    }

    public static void main(String[] args) {
        QueueUsingStacks queue = new QueueUsingStacks();
        queue.offer(10); queue.offer(20);
        System.out.println(queue.poll());
    }
}
