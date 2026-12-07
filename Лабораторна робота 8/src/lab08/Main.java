package lab08;

import java.util.Map;
import java.util.Set;

/**
 * Лабораторна робота №8 (у методичці №12). Варіант 2.
 * Головний клас для демонстрації роботи з HashSet, TreeMap та HashMap.
 *
 * Студент: Березовський Тимур
 * Група: ЦК-41
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== Лабораторна робота №8. Колекції. HashSet та Map. Варіант 2 ===");
        System.out.println("Студент: Березовський Тимур | Група: ЦК-41\n");

        // 1. Створення фірми та директора
        Employee director = new Employee("Олександр", "Коваленко", 120000.0);
        Firm firm = new Firm("TechSolutions", director);

        // 2. Створення відділу розробки
        Employee devHead = new Employee("Ігор", "Мельник", 85000.0);
        Department devDept = new Department("Відділ розробки", devHead);
        Employee sydorenko = new Employee("Максим", "Сидоренко", 95000.0);
        devDept.addEmployee(new Employee("Андрій", "Шевченко", 60000.0));
        devDept.addEmployee(sydorenko);
        devDept.addEmployee(new Employee("Тетяна", "Кравченко", 50000.0));

        // Перевірка унікальності у HashSet: спроба додати дублікат працівника
        boolean duplicateAdded = devDept.addEmployee(new Employee("Максим", "Сидоренко", 95000.0));
        firm.addDepartment(devDept);

        // 3. Створення відділу тестування
        Employee qaHead = new Employee("Олена", "Бондаренко", 65000.0);
        Department qaDept = new Department("Відділ тестування", qaHead);
        qaDept.addEmployee(new Employee("Дмитро", "Козак", 45000.0));
        qaDept.addEmployee(new Employee("Юлія", "Лисенко", 48000.0));
        firm.addDepartment(qaDept);

        // Виведення структури фірми
        System.out.println(firm);
        System.out.println("Директор: " + firm.getDirector());
        System.out.println("Спроба додати дублікат працівника у HashSet: " + (duplicateAdded ? "додано" : "відхилено (дублікат)"));
        System.out.println("Відділи фірми (Set<Department>):");
        for (Department d : firm.getDepartments()) {
            System.out.println(" * " + d);
        }
        System.out.println();

        // -------------------------------------------------------------
        // Задача 1: максимальна зарплата (нетипізований ітератор - a)
        // -------------------------------------------------------------
        System.out.println("1) Максимальна заробітна платня (нетипізований ітератор - a):");
        double maxSalary = firm.findMaxSalary();
        System.out.printf("   Результат: %.2f грн%n%n", maxSalary);

        // -------------------------------------------------------------
        // Задача 2: відділ, де працівник отримує більше начальника (for-each - c)
        // -------------------------------------------------------------
        System.out.println("2) Відділ, де працівник отримує більше за начальника (for-each - c):");
        Department foundDept = firm.findDepartmentWithEmployeeEarningMoreThanHead();
        if (foundDept != null) {
            System.out.println("   Знайдено відділ: " + foundDept.getName());
            System.out.println("   Начальник відділу: " + foundDept.getHead());
            System.out.println("   Працівники відділу:");
            for (Employee emp : foundDept.getEmployees()) {
                String note = emp.getSalary() > foundDept.getHead().getSalary() ? " <-- БІЛЬШЕ НІЖ У НАЧАЛЬНИКА" : "";
                System.out.println("     - " + emp + note);
            }
        } else {
            System.out.println("   Такого відділу немає");
        }
        System.out.println();

        // -------------------------------------------------------------
        // Задача 3: множина всіх співробітників фірми (типізований ітератор - b)
        // -------------------------------------------------------------
        System.out.println("3) Множина всіх співробітників фірми (типізований ітератор - b):");
        Set<Employee> allEmployees = firm.getAllEmployees();
        int index = 1;
        for (Employee emp : allEmployees) {
            System.out.printf("   %2d. %s%n", index++, emp);
        }
        System.out.println();

        // -------------------------------------------------------------
        // Додатково (TreeMap): фонд оплати праці по відділах (відсортований за назвою)
        // -------------------------------------------------------------
        System.out.println("4) Фонд оплати праці по відділах (TreeMap<String, Double>):");
        Map<String, Double> budgets = firm.getSalaryBudgetByDepartment();
        for (Map.Entry<String, Double> entry : budgets.entrySet()) {
            System.out.printf("   * %-20s -> %.2f грн%n", entry.getKey(), entry.getValue());
        }
        System.out.println();

        // -------------------------------------------------------------
        // Додатково (HashMap): довідник працівників (пошук ролі та відділу за O(1))
        // -------------------------------------------------------------
        System.out.println("5) Пошук посади та відділу працівника через HashMap<Employee, String>:");
        Map<Employee, String> positions = firm.mapEmployeesToPositions();
        Employee searchKey = new Employee("Максим", "Сидоренко", 95000.0);
        System.out.println("   Шукаємо: " + searchKey.getFullName());
        System.out.println("   Знайдено в HashMap: " + positions.get(searchKey));
        System.out.println("   Усього записів у довіднику: " + positions.size());
    }
}
