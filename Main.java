import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LockerRoom room = new LockerRoom(10);

        // Task 1: бастапқы 6 шкаф
        room.addLocker(10);
        room.addLocker(20);
        room.addLocker(20);
        room.addLocker(30);
        room.addLocker(50);
        room.addLocker(80);

        System.out.println("Commands: put <name> <bag> | take <name> | where <name> | status | report | task4 <barcode> | exit");

        while (true) {
            String zhol = scanner.nextLine().trim();
            if (zhol.isEmpty()) continue;

            String[] sozder = zhol.split("\\s+");
            String komanda = sozder[0];

            // ЕҢ МАҢЫЗДЫ ЖЕР: қате болса программа құламайды, Error шығарады
            try {
                if (komanda.equals("exit")) {
                    break;
                } else if (komanda.equals("status")) {
                    room.status();
                } else if (komanda.equals("report")) {
                    room.report();
                } else if (komanda.equals("put")) {
                    if (sozder.length < 3 || !sanBa(sozder[2])) {
                        System.out.println("Error: wrong input. Use: put <name> <bag>");
                        continue;
                    }
                    String aty = sozder[1];
                    int kolem = Integer.parseInt(sozder[2]);
                    Student st = new Student(aty, kolem);
                    room.put(st);
                } else if (komanda.equals("take")) {
                    if (sozder.length < 2) {
                        System.out.println("Error: wrong input. Use: take <name>");
                        continue;
                    }
                    room.take(sozder[1]);
                } else if (komanda.equals("where")) {
                    if (sozder.length < 2) {
                        System.out.println("Error: wrong input. Use: where <name>");
                        continue;
                    }
                    room.where(sozder[1]);
                } else if (komanda.equals("task4")) {
                    if (sozder.length < 2) {
                        System.out.println("Error: wrong input. Use: task4 <barcode>");
                        continue;
                    }
                    task4Oryn(sozder[1]);
                } else {
                    System.out.println("Error: unknown command");
                }
            } catch (IllegalArgumentException e) {
                // Мысалы: put Erlan 120 болса, Student осы қатеңі лақтырады
                // Біз оны ұстап, Error қылып шығарамыз, программа құламайды
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println("Error: wrong input");
            }
        }
        scanner.close();
    }

    // Сан ба, жоқ па деп тексереді: "15" -> true, "abc" -> false
    public static boolean sanBa(String text) {
        if (text == null || text.isEmpty()) return false;
        for (int i = 0; i < text.length(); i++) {
            if (!Character.isDigit(text.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    // Task 4: barcode бойынша өзіңнің күнің
    public static void task4Oryn(String barcode) {
        // Barcode дұрыс па деп тексереміз, болмаса құламаймыз
        if (barcode.length() != 6 || !sanBa(barcode)) {
            System.out.println("Error: barcode must be 6 digits");
            return;
        }

        LockerRoom room = new LockerRoom(10);
        room.addLocker(10);
        room.addLocker(20);
        room.addLocker(20);
        room.addLocker(30);
        room.addLocker(50);
        room.addLocker(80);

        // 1. S1...S6 сөмке қояды
        for (int i = 0; i < 6; i++) {
            int d = barcode.charAt(i) - '0';
            int bag = (d + 1) * 5;
            Student s = new Student("S" + (i + 1), bag);
            room.put(s);
        }

        // 2. S2 және S5 алады
        room.take("S2");
        room.take("S5");

        // 3. S7 - 40л, S8 - 15л
        room.put(new Student("S7", 40));
        room.put(new Student("S8", 15));

        // 4. Report
        room.report();
    }
}