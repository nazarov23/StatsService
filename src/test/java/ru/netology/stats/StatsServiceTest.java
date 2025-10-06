package ru.netology.stats;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StatsServiceTest {

    @Test
    void shouldCalculateTotalSales() {
        StatsService service = new StatsService();
        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        long expected = 180;

        long actual = service.calculateTotalSales(sales);

        assertEquals(expected, actual);
    }

    @Test
    void shouldCalculateAverageSales() {
        StatsService service = new StatsService();
        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        long expected = 15;

        long actual = service.calculateAverageSales(sales);

        assertEquals(expected, actual);
    }

    @Test
    void shouldFindPeakSalesMonth() {
        StatsService service = new StatsService();
        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        int expected = 8; // Последний месяц с максимальными продажами (20)

        int actual = service.findPeakSalesMonth(sales);

        assertEquals(expected, actual);
    }

    @Test
    void shouldFindMinSalesMonth() {
        StatsService service = new StatsService();
        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        int expected = 9; // Месяц с минимальными продажами (7)

        int actual = service.findMinSalesMonth(sales);

        assertEquals(expected, actual);
    }

    @Test
    void shouldCountMonthsBelowAverage() {
        StatsService service = new StatsService();
        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        int expected = 5; // Месяцы с продажами ниже 15: 8, 13, 7, 14, 14

        int actual = service.countMonthsBelowAverage(sales);

        assertEquals(expected, actual);
    }

    @Test
    void shouldCountMonthsAboveAverage() {
        StatsService service = new StatsService();
        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        int expected = 5; // Месяцы с продажами выше 15: 17, 20, 19, 20, 18

        int actual = service.countMonthsAboveAverage(sales);

        assertEquals(expected, actual);
    }

    @Test
    void shouldHandleEmptyArray() {
        StatsService service = new StatsService();
        long[] sales = {};

        assertEquals(0, service.calculateTotalSales(sales));
        assertEquals(0, service.calculateAverageSales(sales));
        assertEquals(1, service.findPeakSalesMonth(sales)); // Для пустого массива вернет 1
        assertEquals(1, service.findMinSalesMonth(sales)); // Для пустого массива вернет 1
        assertEquals(0, service.countMonthsBelowAverage(sales));
        assertEquals(0, service.countMonthsAboveAverage(sales));
    }
}