import java.util.Stack;

/**
 * @Author ivem
 * @Date Created in 2021/8/9 18:19
 * @Description 232.用栈实现队列
 */
public class MyQueue {

   Stack<Integer> inStack;
   Stack<Integer> outStack;

    public MyQueue() {
        inStack = new Stack<>();
        outStack = new Stack<>();
    }

    // 入队
    public void push(int x) {
        inStack.push(x);
    }

    // 出队
    public int pop() {
        if(outStack.isEmpty())
            in2out();
        return outStack.pop();
    }

    // 获取队首元素
    public int top() {
        if(outStack.isEmpty())
            in2out();
        return outStack.peek();
    }

    public boolean empty() {
        return inStack.isEmpty() && outStack.isEmpty();
    }

    private void in2out(){
        while (!inStack.isEmpty()){
            outStack.push(inStack.pop());
        }
    }

    @Override
    public String toString() {
        return "MyQueue{" +
                "inStack=" + inStack +
                ", outStack=" + outStack +
                '}';
    }

    public static void main(String[] args) {

        MyQueue myQueue = new MyQueue();
        for (int i = 0; i < 5; i++) {
            // 入队操作
            myQueue.push(i + 1);
        }
        // 默认栈toString方法:栈顶[1, 2, 3, 4, 5]栈底
        // front 1 2 3 4 5 tail
        System.out.println(myQueue);
        // 出队操作
        myQueue.pop();
        // front 2 3 4 5 tail
        System.out.println(myQueue);
        System.out.println(myQueue.top());

    }
}
