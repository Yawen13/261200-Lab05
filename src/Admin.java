import java.time.LocalDate;

public class Admin extends User {



    public Admin(){

        super();

    }



    public Admin(String name, int year, int month, int day) {

        super(name, year, month, day);

    }



    @Override

    public String getInfo() {

        return super.getInfo() + " | User type: admin";

    }



    public String getInfo(boolean full) {

        if (full) {

            return getInfo() + " | Today: " + LocalDate.now();

        } else {

            return "Name: " + getName();

        }

    }

    public int getAge() {
        return LocalDate.now().getYear() - dob.getYear();
    }
    
    @Override
    public String getBirthdayGreeting() {
        String baseMessage = super.getBirthdayGreeting();
        if (isBirthday()) {
            return baseMessage + " You are " + getAge() + " years old!";
        } else {
            return baseMessage;
        }
    }

}