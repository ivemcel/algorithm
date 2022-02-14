package com.company;
/**
 * @Author ivem
 * @Date Created in 2021/8/7 17:40
 * @Description 线性查找
 */
public class LinearSearch {
    private LinearSearch(){}

    public static <E> int search(E[] data, E target){
        // 循环不变量
        for (int i = 0; i < data.length; i++) {
            // 确认data[i]是否是目标
            // 循环体
            if(data[i].equals(target))
                return i;
        }
        return -1;
    }

    public static void main(String[] args) {
        //Integer[] data = {21, 34, 41, 68, 54, 23};
        int[] dataSize = {1000000, 10000000};
        for(int n:dataSize){
            Integer[] data = ArrayGenerator.generateOrderedArray(n);
            long startTime = System.nanoTime();
            for (int k = 0; k < 100; k++) {
                LinearSearch.search(data, n);
            }
            long endTime = System.nanoTime();
            double time = (endTime - startTime) / 1000000000.0;
            System.out.println("n = " + n + ", runs:" + time + "s");
        }


        Student[] students = {
                new Student("Alice"),
                new Student("Tom"),
                new Student("Jack")
        };
        Student tom = new Student("tom");
        int res2 = LinearSearch.search(students, tom);
        System.out.println(res2);
    }
}
