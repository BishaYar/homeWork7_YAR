public class Main {
    public static void main(String[] args) {

        //task 1
        System.out.println("Task 1");
        int firstFriday = 6;
        for (int i = 0; i < 31; i++) {
            if (firstFriday <= 31) {
                System.out.println("Сегодня пятница, " + firstFriday + " число. Необходимо подготовить отчет.");
            }
            firstFriday += 7;
        }

        //task 2
        System.out.println("Task 2 do_while");
        int dist = 0, allDist = 42_195;
        int i = 1;
        do {
            System.out.println(i + " Держитесь! Осталось " + allDist + " метров.");
            dist += 500;
            allDist -= 500;
            i++;
        }
        while (dist <= 42_195);

        System.out.println("Task 2 for");
        i = 0;
        for (int j = 42_195; j > 0; j = j - 500) {
            i++;
            System.out.println(i + " Держитесь! Осталось " + j + " метров.");
        }

        //task 3
        System.out.println("-------------Task 3---------------");
        int day = 0, sum = 700;
        while (sum > 0) {
            day++;
            if (day % 5 == 0) {
                continue;
            }
            sum = sum - 100;
        }
        System.out.println("Вы можете оставить автомобиль на " + day + " дней.");

        sum = 500;
        day = 0;
        for (; ; ) {
            if (sum <= 0)
                break;
            day++;
            if (day % 5 == 0) {
                continue;
            }
            sum = sum - 100;
        }
        System.out.println("Вы можете оставить автомобиль на " + day + " дней.");

        //task 4
        System.out.println("Task 4");
        int mounth = 0;
        double total = 0.0;
        while (true) {
            mounth++;
            if (total >= 12_000_000) {
                break;
            }
            if (mounth % 6 == 0) {
                total *= 1.07;
            }
            total += 15000;
            System.out.println("За " + mounth + " накоплено " + String.format("%.2f", total) + " рублей.");
        }

        //task 5
        System.out.println("Task 5");
        int charge = 20, minute = 0, overheats = 0;
        while (charge <= 100 && overheats <= 3) {
            minute++;
            if (minute % 10 == 0) {
                overheats++;
                if (overheats == 3) {
                    System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "%.");
                    break;
                }
                System.out.println("Устройство перегрето, зарядка прервана на 2 минуты");
                minute += 2;
                continue;
            }
            charge = charge + 2;
        }
        System.out.println("Время зарядки составило " + minute + " минут");
    }
}