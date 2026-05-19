package testdemo4;

public class Course {
    private String code;
    private String name;
    private double credit;

    public Course(String code, String name, double credit) {
        if(code==null||code.trim().isEmpty()){
            throw new IllegalArgumentException("警告:课程编号为空");
        }else{
            this.code=code;
        }
        if(name==null||name.trim().isEmpty()){
            throw new IllegalArgumentException("警告:课程名为空");
        }else{
            this.name=name;
        }
        if(credit<0){
            throw new IllegalArgumentException("警告:学分非法");
        }else{
            this.credit=credit;
        }
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        if(code==null||code.trim().isEmpty()){
            throw new IllegalArgumentException("警告:课程编号为空");
        }else{
            this.code=code;
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name==null||name.trim().isEmpty()){
            throw new IllegalArgumentException("警告:课程名为空");
        }else{
            this.name=name;
        }
    }

    public double getCredit() {
        return credit;
    }

    public void setCredit(double credit) {
        if(credit<=0){
            throw new IllegalArgumentException("警告:学分非法");
        }else{
            this.credit=credit;
        }
    }

    @Override
    public boolean equals(Object obj) {
        if(this==obj){return true;}
        if(obj==null||getClass()!=obj.getClass()){return false;}
        Course c=(Course)obj;
        return code.equals(c.code);
    }

    @Override
    public int hashCode() {
        return code.hashCode();
    }

    @Override
    public String toString() {
        String s="课程类:课程编号:"+code+", 课程名:"+name+", 学分"+credit;
        return s;
    }
    
}
