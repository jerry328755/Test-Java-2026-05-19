package testdemo4;

public class Student {
    private String id;
    private String name;
    private int age;
    public Student(String id, String name, int age) {
        if(id==null||id.trim().isEmpty()){
            throw new IllegalArgumentException("警告:学号为空");
        }else{
            this.id = id;
        }
        if(name==null||name.trim().isEmpty()){
            throw new IllegalArgumentException("警告:姓名为空");
        }else{
            this.name=name;
        }
        if(age<0||age>120){
            throw new IllegalArgumentException("警告:年龄非法");
        }else{
            this.age=age;
        }
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
        if(id==null||id.trim().isEmpty()){
            throw new IllegalArgumentException("警告:学号为空");
        }else{
            this.id = id;
        }
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        if(name==null||name.trim().isEmpty()){
            throw new IllegalArgumentException("警告:姓名为空");
        }else{
            this.name=name;
        }
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        if(age<0||age>120){
            throw new IllegalArgumentException("警告:年龄非法");
        }else{
            this.age=age;
        }
    }
    @Override
    public boolean equals(Object obj) {
        if(this==obj){return true;}
        if(obj==null||getClass()!=obj.getClass()){return false;}
        Student s=(Student)obj;
        return id.equals(s.id);
    }
    @Override
    public int hashCode() {
        return id.hashCode();
    }
    @Override
    public String toString() {
        String s="学生类:学号:"+id+", 姓名:"+name+", 年龄"+age;
        return s;
    }
    
}
