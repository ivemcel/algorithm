import java.io.IOException;

public class Main {

    public static void main(String[] args) throws IOException {

        // 泛型中不能存放基本数据类型
        Array<Integer> arr = new Array();
        for (int i = 0; i < 10; i++) {
            arr.addLast(i);
        }

    }
}
