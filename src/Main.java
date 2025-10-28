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
        } else {
            if (clientOS != 0 && clientDeviceYear > 2015) {
                System.out.println("Установите версию приложения для Android по ссылке");
                //} else {
                // System.out.println("Установите версию приложения для iOS по ссылке");
            }

            //Задача № 3

            int year = 2022;
            if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0 || year > 1584) {
                System.out.println("високосный");
            } else {
                System.out.println("невисокосный");

                // Задача № 4

                int deliveryDistance = 10;
                if (deliveryDistance < 20) {
                    System.out.println(" Доставка карты займет сутки ");
                }
                if (deliveryDistance >= 20 && deliveryDistance < 60) {
                    System.out.println(" Доставка карты займет 2-е суток ");
                }
                if (deliveryDistance >= 60 && deliveryDistance <= 100) {
                    System.out.println(" Доставка карты займет 3-е суток");
                } else {
                    if (deliveryDistance > 100) {
                        System.out.println(" Доставка карт не осуществляется ");

                        // Задача № 5

                        int monthNumber = 1;
                        switch (monthNumber) {
                            case 1:
                                System.out.println(" Январь - Зима");
                                break;
                            case 2:
                                System.out.println(" Февраль - Зима");
                                break;
                            case 3:
                                System.out.println(" Март - Весна");
                                break;
                            case 4:
                                System.out.println(" Апрель - Весна");
                                break;
                            case 5:
                                System.out.println(" Май - Весна");
                                break;
                            case 6:
                                System.out.println(" Июнь - Лето");
                                break;
                            case 7:
                                System.out.println(" Июлб - Лето");
                                break;
                            case 8:
                                System.out.println(" Август - Лето");
                                break;
                            case 9:
                                System.out.println(" Сентябрь - Осень");
                                break;
                            case 10:
                                System.out.println(" Октябрь - Осень");
                                break;
                            case 11:
                                System.out.println(" Ноябрь -Осень");
                                break;
                            case 12:
                                System.out.println(" Декабрь -Зима");
                                break;
                            default:
                                System.out.println(" Такого месяца не существует");
                        }

                    }
                }
            }
        }

    }
}




