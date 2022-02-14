import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

/**
 * @Author ivem
 * @Date Created in 2021/8/10 16:35
 * @Description  225.用队列实现栈
 */
public class MyStack {

    Queue<Integer> queue;

    public MyStack(){
        queue = new LinkedList<>();
    }

    // 将一个元素压入栈
    public void push(int x){
        // 先获取原队列中的元素个数，然后将新元素入队，最后对原队列中的元素执行出队入队
        int n = queue.size();
        queue.offer(x);
        for (int i = 0; i < n; i++) {
            queue.offer(queue.poll());
        }
    }

    // 删除并返回栈顶元素
    public int pop(){
        return queue.poll();
    }

    // 获取栈顶元素
    public int top(){
        return queue.peek();
    }

    // 判断栈是否为空
    public boolean empty(){
        return queue.isEmpty();
    }

    @Override
    public String toString() {
        return "MyStack{" +
                "queue=" + queue +
                '}';
    }

    public static void main(String[] args) {

        MyStack myStack = new MyStack();
        for (int i = 0; i < 3; i++) {
            myStack.push(i + 1);
        }
        // 默认队列toString方法:队首[1, 2, 3]队尾
        System.out.println(myStack);
        myStack.pop();
        System.out.println(myStack);
        System.out.println(myStack.top());

    }
}
