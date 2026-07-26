import java.time.LocalDate;
public class Lab05 {
    public static void main(String[] args){

        User Sylvester = new User("Sylvester",3000,7,6);
        System.out.println(Sylvester.getInfo());

        Admin nicolas = new Admin("nicolas", 1964, 1, 7);
        System.out.println(nicolas.getInfo());

        System.out.println(nicolas.getInfo(true));
        System.out.println(nicolas.getInfo(false));

        LocalDate today = LocalDate.now();
        int currentMonth = today.getMonthValue();
        int currentDay = today.getDayOfMonth();


        User user = new User("Alice", 2000, currentMonth, currentDay);
        Admin admin = new Admin("Nicolas", 1964, currentMonth, currentDay);


        System.out.println(user.getBirthdayGreeting());
        System.out.println(admin.getBirthdayGreeting());
    }
}