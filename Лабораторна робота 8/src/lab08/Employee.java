package lab08;

import java.util.Objects;

/**
 * Лабораторна робота №8 (у методичці №12). Варіант 2.
 * Клас "Працівник" (ім'я, прізвище, заробітна платня).
 * Перевизначено equals() та hashCode() для коректної роботи з HashSet та HashMap.
 *
 * Студент: Березовський Тимур
 * Група: ЦК-41
 */
public class Employee {
    private final String firstName;
    private final String lastName;
    private final double salary;

    public Employee(String firstName, String lastName, double salary) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.salary = salary;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public double getSalary() {
        return salary;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Employee employee = (Employee) o;
        return Double.compare(employee.salary, salary) == 0
                && Objects.equals(firstName, employee.firstName)
                && Objects.equals(lastName, employee.lastName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName, salary);
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + " (" + salary + " грн)";
    }
}
