public class Person {
    private String firstName;
    private String lastName;
    private String gender;
    public String getFirstName() {
        return firstName;
    }
    public String getGender() {
        return gender;
    }
    public String getLastName() {
        return lastName;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public boolean equals(Person p){
        if (lastName == p.lastName && firstName == p.firstName && gender == p.gender){
            return true;
        }
        return false;
    }
}



