package com.company;


public class Student {
    private String name;

    public Student(String name){
        this.name = name;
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
