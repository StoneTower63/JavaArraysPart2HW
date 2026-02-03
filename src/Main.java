public class Main {
    public static void main(String[] args) {
        //Задание 1
        System.out.println("Задание 1");
        int[] payments = new int[5];
        payments[0] = 3883;
        payments[1] = 2842;
        payments[2] = 2348343;
        payments[3] = 23292;
        payments[4] = 232;
        int sum = 0;
        for (int i = 0; i < payments.length; i++) {
            sum += payments[i];
        }
        System.out.println("Сумма трат за месяц составила " + sum + " рублей");
        //Задание 2
        System.out.println("Задание 2");
        int minSum = payments[0];
        int maxSum = payments[0];
        for (int i = 1; i < payments.length; i++) {
            if (payments[i] < minSum) {
                minSum = payments[i];
            }
            if (payments[i] > maxSum) {
                maxSum = payments[i];
            }
        }
        System.out.println("Минимальная сумма трат за неделю составила " + minSum + " рублей.");
        System.out.println("Максимальная сумма трат за неделю составила " + maxSum + " рублей.");
        //Задание 3
        System.out.println("Задание 3");
        double average;
        average = (double) sum / payments.length;
        System.out.println("Средняя сумма трат за месяц составила " + average + " рублей");
        //Задача 4
        System.out.println("Задача 4");
        char[] reverseFullName = {'n', 'a', 'v', 'I', ' ', 'v', 'o', 'n', 'a', 'v', 'I'};
        for (int i = 0; i < reverseFullName.length / 2; i++) {
            char temp = reverseFullName[i];
            reverseFullName[i] = reverseFullName[reverseFullName.length - 1 - i];
            reverseFullName[reverseFullName.length - 1 - i] = temp;
        }
        for (int i = 0; i < reverseFullName.length; i++) {
            System.out.print(reverseFullName[i]);
        }

        //Конец домашнего задания
    }
}