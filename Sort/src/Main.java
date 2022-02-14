public class Main {

    public static int sumNums(int n) {
        int sum = 0;
        if(n <= 0){
             sum = n;
        }else {
            sum =sumNums(n-1) + n;
        }
        return sum;
    }

    public static void main(String[] args) {
        System.out.println(sumNums(3));
    }
}
