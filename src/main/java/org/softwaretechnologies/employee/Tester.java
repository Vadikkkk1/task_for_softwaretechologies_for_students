package org.softwaretechnologies.employee;

import java.time.LocalDate;
import java.time.YearMonth;

public class Tester extends Employee {

    public Tester(String name, int baseSalary) {
        super(name, baseSalary);
    }

    /**
     * Зарплата тестировщика за месяц: baseSalary * количество дней в месяце в текущем году.
     */
    @Override
    public int getMonthSalary(int month) {
        return baseSalary * YearMonth.of(LocalDate.now().getYear(), month).lengthOfMonth();
    }
}
