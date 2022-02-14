/**
 * @Author ivem
 * @Date Created in 2021/8/8 11:59
 * @Description 自定义Student类
 */

public class Student implements Comparable<Student>{

    private String name;
    private int score;

    public Student(String name, int score) {
        this.name = name;
        this.score = score;
    }

    @Override
    public int compareTo(Student o) {
        return o.score - this.score;
    }

    @Override
    public boolean equals(Object student) {
        if(this == student)
            return true;
        if(student == null)
            return false;
        if(this.getClass() != student.getClass())
            return false;

        Student another = (Student)student;
        return this.score == another.score;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", score=" + score +
                '}';
    }

    public static void main(String[] args) {
        Array<Student> arr = new Array<>();
        arr.addLast(new Student("Alice", 78));
        arr.addLast(new Student("Bob", 84));
        arr.addLast(new Student("Charlie", 96));
        // 将arr当做字符串(通过toString实现)再打印出来，
        System.out.println(arr);
    }
}
