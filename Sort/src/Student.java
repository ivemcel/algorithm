/**
 * @Author ivem
 * @Date Created in 2021/8/7 18:54
 * @Description Student类
 */
public class Student<toString> implements Comparable<Student>{
    private String name;
    private int score;

    public Student(String name, int score){
        this.name = name;
        this.score = score;
    }

    @Override
    public int compareTo(Student another){
//        if(this.score < another.score)
//            return -1;
//        else if(this.score == another.score)
//            return 0;
//        return 1;
        //从小到大排序
        //return this.score - another.score;
        return another.score - this.score;
    }
    @Override
    public String toString(){
        return String.format("Student(name: %s, score: %d)", name, score);
    }

    /**
     * ==是比较内存地址是否相同
     * equals是比较内存地址中的值是否相同
     */
    @Override
    public boolean equals(Object student){
        if(this == student)
            return true;
        if(student == null)
            return false;
        if(this.getClass() != student.getClass())
            return false;
        Student another = (Student)student;
        return this.name.toLowerCase().equals(another.name.toLowerCase());
    }

}
