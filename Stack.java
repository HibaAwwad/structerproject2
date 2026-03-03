
    public class Stack {
        final static int SIZE = 25;
        Object[] stack;
        int top;



        public Stack() {
            this(SIZE);
        }

        public Stack(int size2) {
            stack = new Object[SIZE];
            top = -1;
        }

        private int getSize() {
            return top + 1;
        }

        public boolean isFull() {
            return top == stack.length - 1;
        }

        public boolean isEmpty() {
            return top == -1;
        }

        public boolean push(Object obj) {
            if (isFull())
                return false;
            stack[++top] = obj;
            return true;
        }

        public Object pop() {
            if (isEmpty())
                return null;
            return stack[top--];
        }

        public Object peek() {
            if (isEmpty())
                return null;
            return stack[top];
        }

        public void printStack(Stack s1) {
            Stack s2 = new Stack(s1.getSize());
            while (!s1.isEmpty()) {
                System.out.println(s1.peek().toString());
                s2.push(s1.pop());
            }
            while (!s2.isEmpty()) {
                s1.push(s2.pop());
            }
        }

        public Stack sortStack() {
            Stack newStack = new Stack();
            while (!isEmpty()) {
                Object temp = pop();
                while (!newStack.isEmpty() && ((Integer) newStack.peek()) > ((Integer) temp)) {
                    push(newStack.pop());
                }
                newStack.push(temp);
            }
            Stack reversedStack = new Stack();
            while (!newStack.isEmpty()) {
                reversedStack.push(newStack.pop());
            }
            return reversedStack;
        }

    }
