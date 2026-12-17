package org.softwaretechnologies.employee;

public class Programmer extends Employee {

    public Programmer(String name, int baseSalary) {
        super(name, baseSalary);
    }

    /**
     * Зарплата программиста всегда равна базовой.
     */
    @Override
    public int getMonthSalary(int month) {
        return baseSalary;
    }
}
