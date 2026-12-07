package lab08;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * Лабораторна робота №8 (у методичці №12). Варіант 2.
 * Клас "Відділ" (назва, начальник відділу, множина працівників HashSet).
 *
 * Студент: Березовський Тимур
 * Група: ЦК-41
 */
public class Department {
    private final String name;
    private final Employee head;
    private final Set<Employee> employees;

    public Department(String name, Employee head) {
        this.name = name;
        this.head = head;
        this.employees = new HashSet<>();
    }

    public String getName() {
        return name;
    }

    public Employee getHead() {
        return head;
    }

    public Set<Employee> getEmployees() {
        return employees;
    }

    public boolean addEmployee(Employee employee) {
        if (employee == null) {
            return false;
        }
        return this.employees.add(employee);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Department that = (Department) o;
        // Порівнюємо за незмінними полями (назва та начальник), щоб додавання працівників не ламало хеш-код у Set
        return Objects.equals(name, that.name) && Objects.equals(head, that.head);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, head);
    }

    @Override
    public String toString() {
        return "Відділ \"" + name + "\" [Начальник: " + head.getFullName() + ", працівників: " + employees.size() + "]";
    }
}
