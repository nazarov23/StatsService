package ru.netology.stats;

public class StatsService {

    // 1. Сумма всех продаж
    public long calculateTotalSales(long[] sales) {
        long total = 0;
        for (long sale : sales) {
            total += sale;
        }
        return total;
    }

    // 2. Средняя сумма продаж в месяц
    public long calculateAverageSales(long[] sales) {
        if (sales.length == 0) {
            return 0;
        }
        return calculateTotalSales(sales) / sales.length;
    }

    // 3. Номер месяца с пиком продаж (последний месяц с максимальными продажами)
    public int findPeakSalesMonth(long[] sales) {
        int peakMonth = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= sales[peakMonth]) {
                peakMonth = i;
            }
        }
        return peakMonth + 1;
    }

    // 4. Номер месяца с минимумом продаж (последний месяц с минимальными продажами)
    public int findMinSalesMonth(long[] sales) {
        int minMonth = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] <= sales[minMonth]) {
                minMonth = i;
            }
        }
        return minMonth + 1;
    }

    // 5. Количество месяцев с продажами ниже среднего
    public int countMonthsBelowAverage(long[] sales) {
        long average = calculateAverageSales(sales);
        int count = 0;
        for (long sale : sales) {
            if (sale < average) {
                count++;
            }
        }
        return count;
    }

    // 6. Количество месяцев с продажами выше среднего
    public int countMonthsAboveAverage(long[] sales) {
        long average = calculateAverageSales(sales);
        int count = 0;
        for (long sale : sales) {
            if (sale > average) {
                count++;
            }
        }
        return count;
    }
}