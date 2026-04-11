package javadev.encap;

public class Student {
    private int roll;
    private String student;
    private double per;

    public void setStudent(int roll , String student , double per) {
        if (roll<=0){
            System.out.println("Roll no Cannot be ZERO!!!");
        }
        else this.roll = roll;
        this.student = student;
        this.per = per;
    }
    public void showStudent(){
        System.out.println("Roll = "+roll);
        System.out.println( "Student = "+student);
        System.out.println("Percentage =" +per);
    }
}
