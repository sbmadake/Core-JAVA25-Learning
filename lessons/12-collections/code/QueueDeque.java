import java.util.*;

public class QueueDeque {
    record Task(String name, int priority) {}

    public static void main(String[] args) {
        Queue<String> q = new ArrayDeque<>();            // FIFO
        q.offer("first"); q.offer("second");
        System.out.println(q.poll() + ", then " + q.peek());

        Deque<Integer> stack = new ArrayDeque<>();       // LIFO (use instead of Stack)
        stack.push(1); stack.push(2); stack.push(3);
        System.out.println(stack.pop() + " " + stack);

        PriorityQueue<Task> pq = new PriorityQueue<>(Comparator.comparingInt(Task::priority));
        pq.add(new Task("write report", 3));
        pq.add(new Task("fix prod bug", 1));
        pq.add(new Task("lunch", 2));
        while (!pq.isEmpty()) System.out.println(pq.poll());

        // balanced parentheses using a stack
        System.out.println(balanced("{[()]}") + " " + balanced("{[(])}"));
    }

    static boolean balanced(String s) {
        Deque<Character> st = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            switch (c) {
                case '(', '[', '{' -> st.push(c);
                case ')' -> { if (st.isEmpty() || st.pop() != '(') return false; }
                case ']' -> { if (st.isEmpty() || st.pop() != '[') return false; }
                case '}' -> { if (st.isEmpty() || st.pop() != '{') return false; }
                default -> {}
            }
        }
        return st.isEmpty();
    }
}
