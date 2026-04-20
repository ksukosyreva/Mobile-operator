public class Main {
    public static void main(String[] args) {
        int wallet = 150;
        int deposit = 1200;
        int bonus;
        if (deposit > 1000) {
            bonus = deposit / 100;
        } else {
            bonus = 0;
        }
        System.out.println("Итого на счету:" + (bonus + deposit + wallet) + "руб.");
    }
}
