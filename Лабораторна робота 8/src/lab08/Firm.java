package lab08;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/**
 * Лабораторна робота №8 (у методичці №12). Варіант 2.
 * Клас "Фірма" (назва, директор, множина відділів HashSet та аналітика через Map).
 *
 * Студент: Березовський Тимур
 * Група: ЦК-41
 */
public class Firm {
    private final String name;
    private final Employee director;
    private final Set<Department> departments;

    public Firm(String name, Employee director) {
        this.name = name;
        this.director = director;
        this.departments = new HashSet<>();
    }

    public String getName() {
        return name;
    }

    public Employee getDirector() {
        return director;
    }

    public Set<Department> getDepartments() {
        return departments;
    }

    public boolean addDepartment(Department department) {
        if (department == null) {
            return false;
        }
        return this.departments.add(department);
    }

    /**
     * Задача 1: Знайти значення максимальної заробітної платні з усіх працівників,
     * включаючи начальників та директора.
     * Спосіб перегляду за Варіантом 2: а) нетипізований ітератор.
     */
    @SuppressWarnings("rawtypes")
    public double findMaxSalary() {
        double maxSalary = director != null ? director.getSalary() : 0.0;

        // а) Нетипізований ітератор для обходу множини відділів
        Iterator deptIt = departments.iterator();
        while (deptIt.hasNext()) {
            Department dept = (Department) deptIt.next();

            if (dept.getHead() != null && dept.getHead().getSalary() > maxSalary) {
                maxSalary = dept.getHead().getSalary();
            }

            // а) Нетипізований ітератор для обходу множини працівників відділу
            Iterator empIt = dept.getEmployees().iterator();
            while (empIt.hasNext()) {
                Employee emp = (Employee) empIt.next();
                if (emp.getSalary() > maxSalary) {
                    maxSalary = emp.getSalary();
                }
            }
        }
        return maxSalary;
    }

    /**
     * Задача 2: Визначити відділ, в якому хоча б один з співробітників
     * отримує заробітну платню вищу за платню свого начальника.
     * Спосіб перегляду за Варіантом 2: c) типізований цикл «for-each».
     */
    public Department findDepartmentWithEmployeeEarningMoreThanHead() {
        // c) Типізований цикл for-each для множини відділів
        for (Department dept : departments) {
            if (dept.getHead() == null) {
                continue;
            }
            double headSalary = dept.getHead().getSalary();

            // c) Типізований цикл for-each для множини працівників відділу
            for (Employee emp : dept.getEmployees()) {
                if (emp.getSalary() > headSalary) {
                    return dept;
                }
            }
        }
        return null;
    }

    /**
     * Задача 3: Скласти множину усіх співробітників фірми, включаючи начальників та директора.
     * Спосіб перегляду за Варіантом 2: b) типізований ітератор.
     */
    public Set<Employee> getAllEmployees() {
        Set<Employee> allEmployees = new HashSet<>();
        if (director != null) {
            allEmployees.add(director);
        }

        // b) Типізований ітератор для множини відділів
        Iterator<Department> deptIt = departments.iterator();
        while (deptIt.hasNext()) {
            Department dept = deptIt.next();
            if (dept.getHead() != null) {
                allEmployees.add(dept.getHead());
            }

            // b) Типізований ітератор для множини працівників відділу
            Iterator<Employee> empIt = dept.getEmployees().iterator();
            while (empIt.hasNext()) {
                Employee emp = empIt.next();
                allEmployees.add(emp);
            }
        }
        return allEmployees;
    }

    /**
     * Додаткова функціональність (TreeMap):
     * Розраховує місячний фонд оплати праці для кожного відділу (включаючи начальника).
     * TreeMap автоматично впорядковує відділи за назвою в алфавітному порядку.
     */
    public Map<String, Double> getSalaryBudgetByDepartment() {
        Map<String, Double> budgets = new TreeMap<>();
        for (Department dept : departments) {
            double total = dept.getHead() != null ? dept.getHead().getSalary() : 0.0;
            for (Employee emp : dept.getEmployees()) {
                total += emp.getSalary();
            }
            budgets.put(dept.getName(), total);
        }
        return budgets;
    }

    /**
     * Додаткова функціональність (HashMap):
     * Формує довідник "Працівник -> Посада / Відділ" для миттєвого пошуку за O(1).
     */
    public Map<Employee, String> mapEmployeesToPositions() {
        Map<Employee, String> positions = new HashMap<>();
        if (director != null) {
            positions.put(director, "Директор фірми");
        }
        for (Department dept : departments) {
            if (dept.getHead() != null) {
                positions.put(dept.getHead(), "Начальник (" + dept.getName() + ")");
            }
            for (Employee emp : dept.getEmployees()) {
                positions.put(emp, "Працівник (" + dept.getName() + ")");
            }
        }
        return positions;
    }

    @Override
    public String toString() {
        return "Фірма \"" + name + "\" (Директор: " + director.getFullName() + ")";
    }
}
