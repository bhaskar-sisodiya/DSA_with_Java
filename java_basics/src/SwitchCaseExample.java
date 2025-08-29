public class SwitchCaseExample {
    public static void main(String[] args) {
        String choice = "PIZZA";
        // switch (choice) {
        //     case "PIZZA", "COKE" -> System.out.println("Hello");
        //     case "BURGER", "CAMPA" -> System.out.println("Hey");
        //     default -> System.out.println("Bye");
        // }

        int price = switch (choice) {
            case "PIZZA", "ICECREAM" -> 200;
            case "BURGER" -> {
                int x = 100;
                int y = 20;
                int z = x + y;
                yield z;
            }
            case "DRINK" -> 50;
            default -> 0;
        };
        System.out.println("Price = " + price);
    }
}
