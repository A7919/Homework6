//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Задача № 1

        int clientOS = 1;
        if (clientOS == 0) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else {
            System.out.println("Установите версию приложения для Android по ссылке");
        }
        // Задача № 2

        int clientDeviceYear = 2014;
        if (clientOS != 0 && clientDeviceYear < 2015) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        }
        if (clientOS == 0 && clientDeviceYear < 2015) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        } else if (clientOS != 0 && clientDeviceYear > 2015) {
            System.out.println("Установите версию приложения для Android по ссылке");
            //} else {
            // System.out.println("Установите версию приложения для iOS по ссылке");
        }

        //Задача № 3

        int year = 2019;
        if (year > 1584 && year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
            System.out.println("високосный");
        } else {
            System.out.println("невисокосный");
        }

        // Задача № 4

        int deliveryDistance = 10;
        if (deliveryDistance < 20) {
            System.out.println("Доставка карты займет сутки ");
        }
        if (deliveryDistance >= 20 && deliveryDistance < 60) {
            System.out.println("Доставка карты займет 2-е суток ");
        }
        if (deliveryDistance >= 60 && deliveryDistance <= 100) {
            System.out.println("Доставка карты займет 3-е суток");
        } else if (deliveryDistance > 100) {
            System.out.println("Доставка карт не осуществляется ");
        }

        // Задача № 5

        int monthNumber = 15;
        switch (monthNumber) {
            case 12:
            case 1:
            case 2:
                System.out.println(" Месяц " + monthNumber + " зима");
                break;
            case 3:
            case 4:
            case 5:
                System.out.println("Месяц " + monthNumber + " весна ");
                break;
            case 6:
            case 7:
            case 8:
                System.out.println("Месяц " + monthNumber + " лето ");
                break;
            case 9:
            case 10:
            case 11:
                System.out.println("Месяц " + monthNumber + " осень ");
                break;
            default:
                System.out.println("Такого месяца не существует");
        }
    }

}








