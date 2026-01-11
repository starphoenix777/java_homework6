package ru.netology.stats.java_homework6.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StatsServiceTest {

    @Test
    public void shouldFindMonthMinSales() {

        StatsService service = new StatsService();

        long [] sales = {14, 11, 9, 3, 16, 4, 12, 6, 10, 8, 15, 5};

        long expected = 4;
        long actual = service.minSales(sales);

        Assertions.assertEquals(expected, actual);

    }

    @Test
    public void shouldFindMonthMaxSales() {

        StatsService service = new StatsService();

        long [] sales = {14, 11, 9, 3, 16, 4, 12, 6, 10, 8, 15, 5};

        long expected = 5;
        long actual = service.maxSales(sales);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldFindSumSales() {

        StatsService service = new StatsService();

        long[] sales = {14, 11, 9, 3, 16, 4, 12, 6, 10, 8, 15, 5};

        long expected = 113;
        long actual = service.sumSales(sales);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldFindAverageSales() {

        StatsService service = new StatsService();

        long[] sales = {14, 11, 9, 3, 16, 4, 12, 6, 10, 8, 15, 5};

        long expected = 9;
        long actual = service.averageSales(sales);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldFindMonthBelowAverageSales() {

        StatsService service = new StatsService();

        long[] sales = {14, 11, 9, 3, 16, 4, 12, 6, 10, 8, 15, 5};

        int expected = 5;
        int actual = service.monthBelowAverage(sales);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldFindMonthAboveAverageSales() {

        StatsService service = new StatsService();

        long[] sales = {14, 11, 9, 3, 16, 4, 12, 6, 10, 8, 15, 5};

        int expected = 6;
        int actual = service.monthAboveAverage(sales);

        Assertions.assertEquals(expected, actual);
    }
}
