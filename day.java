public class day {
    public static void main(String[] args) {

        String day = "Sunday";
        switch (day) {
            case "Saturday":
                System.out.println("Start a Week");

                break;
            case "Thursday":
                System.out.println("Weekend Coming");
                break;

            case "Friday":
                System.out.println("HoliDay");
                break;

            default:
                System.out.println("Normal Day");

        }
    }

}
