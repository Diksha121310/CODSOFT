public class Student {
    private int id;
    private String name;
    private int roll;
    private String grade;
    private String email;
    private String phone;
    private String course;

    public Student(){}
    public Student(String name, int roll, String grade, String email, String phone, String course){
        this.name=name;
        this.roll=roll;
        this.grade=grade;
        this.email=email;
        this.phone=phone;
        this.course=course;
    }
    public Student(int id, String name, int roll, String grade, String email, String phone, String course){
        this(name,roll,grade,email,phone,course);
        this.id=id;
    }
    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id = id;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public int getRoll(){
        return roll;
    }
    public void setRoll(int roll){
        this.roll = roll;
    }
    public String getGrade(){
        return grade;
    }
    public void setGrade(String grade){
        this.grade = grade;
    }
    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public String getPhone(){
        return phone;
    }
    public void setPhone(String phone){
        this.phone = phone;
    }
    public String getCourse(){
        return course;
    }
    public void setCourse(String course){
        this.course = course;
    }
    @Override
    public String toString(){
        return String.format("ID:%d | Name:%s | Roll:%d | Grade:%s | Email:%s | Phone:%s | Course:%s",id,name,roll,grade,email,phone,course);
    }
}

