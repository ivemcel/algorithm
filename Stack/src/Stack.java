/**
 * @Author ivem
 * @Date Created in 2021/8/8 15:13
 * @Description 栈LIFO(Last In First Out)
 */
public interface Stack<E> {
    int getSize();
    boolean isEmpty();
    void push(E e);
    E pop();
    E peek();
}
