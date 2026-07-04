class Student {
    public int roll;
    public String name;
    public String Course;
    public int m1,m2,m3;
    public int total(){
        return m1+m2+m3;
    }
    public double average(){
        return (m1+m2+m3)/3;
    }
    public char grade(){
        if(total()>=90){
            return 'A';
        }
        else if(total()>80){
            return 'B';
        }
        else{
            return 'C';
        }
    }
}

public class Student1{
    public static void main(String[] args){
        Student s1 = new Student();
        s1.roll=10;
        s1.name="Alex";
        s1.Course="Math";
        s1.m1=40;
        s1.m2=30;
        s1.m3=20;
        System.out.println("total= " + s1.total());
        System.out.println("average= " + s1.average());
        System.out.println("grade= " + s1.grade());

    }
}
