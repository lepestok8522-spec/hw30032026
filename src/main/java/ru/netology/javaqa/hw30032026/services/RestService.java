package ru.netology.javaqa.hw30032026.services;

public class RestService {
    public int calculate (int income, int expenses, int threshold) {
        int count = 0; // счётчик месяцев отдыха
        int money = 0; // начальное кол-во денег
        int month = 0;
        while (month < 12) {
            if (money >= threshold) {
                count++;
                money = (money - expenses)/3;
            }
            else {
                money = money + income - expenses;
            }
            month++;
        }
        return count;
    }
}
