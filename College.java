interface university {
    void course();
    void dept();
    
}


class Student implements university {

    public void course(){
        System.out.println("Course of the student is Computer Science");
    }
    public void dept(){
        System.out.println("Department of the student is CSE");
    }
     
}

public class College{
    void main(String[] args) {
        Student s1 = new Student();
        s1.course();
        s1.dept();
        
        
    }
}