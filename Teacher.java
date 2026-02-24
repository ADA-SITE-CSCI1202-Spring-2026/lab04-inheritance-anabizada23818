

public class Teacher extends Person {
    private String department;
    private String[] courses;
    public String[] getCourses() {
        return courses;
    }
    public String getDepartment() {
        return department;
    }
    public void setCourses(String[] courses) {
        this.courses = courses;
    }
    public void setDepartment(String department) {
        this.department = department;
    }

    public boolean equals(Teacher p){
        if (super.equals(p) && courses == p.courses && department == p.department ){
            return true;
        }
        return false;
    }
    
}
