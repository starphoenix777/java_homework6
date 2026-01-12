package ru.netology.stats.java_homework6.service;


public class StatsService {

    public int minSales(long[] sales) {
        int minMonth = 0;

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] <= sales[minMonth]) {
                minMonth = i;
            }
        }

        return minMonth + 1;
    }

    public int maxSales(long[] sales) {
        int maxMonth = 0;

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= sales[maxMonth]) {
                maxMonth = i;
            }
        }

        return maxMonth + 1;
    }

    public long sumSales(long[] sales) {
        long sum = 0;

        for (int i = 0; i < sales.length; i++) {
            sum = sum + sales[i];
        }

        return sum;
    }

    public long averageSales(long[] sales) {

        return sumSales(sales) / sales.length;
    }

    public int monthBelowAverage(long[] sales) {
        int monthBelowAverage = 0;
        long average = averageSales(sales);

        for (long sale : sales) {
            if (sale < average) {
                monthBelowAverage++;
            }
        }

        return monthBelowAverage;
    }

    public int monthAboveAverage(long[] sales) {
        int monthAboveAverage = 0;
        long average = averageSales(sales);

        for (long sale : sales) {
            if (sale > average) {
                monthAboveAverage++;
            }
        }

        return monthAboveAverage;
    }
}


