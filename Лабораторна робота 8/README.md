# Лабораторна робота №8: Колекції. Множина HashSet. Асоціативні масиви Map

**Студент:** Березовський Тимур  
**Група:** ЦК-41  
**Варіант:** № 2  

---

## Зміст
1. [Загальні відомості та варіант](#1-загальні-відомості-та-варіант)
2. [Опис створених класів](#2-опис-створених-класів)
3. [Реалізація завдань варіанта, Set та Map](#3-реалізація-завдань-варіанта-set-та-map)
4. [Код програми](#4-код-програми)
   * [Employee.java](#employeejava)
   * [Department.java](#departmentjava)
   * [Firm.java](#firmjava)
   * [Main.java](#mainjava)
5. [Результати виконання](#5-результати-виконання)
6. [Відповіді на контрольні питання](#6-відповіді-на-контрольні-питання)
7. [Висновки](#7-висновки)

---

## 1. Загальні відомості та варіант

У методичних вказівках робота вказана під номером 12 (як продовження лабораторної роботи №10), проте у навчальному плані вона закріплена як **Лабораторна робота №8**.  
Тема роботи: **Колекції. Множина HashSet. Асоціативні масиви Map**.

Відповідно до завдання, списки `List` (`ArrayList`) з попередньої лабораторної роботи для **Варіанта №2** замінено на множини `Set` (`HashSet`), перевизначено методи `equals()` та `hashCode()`, а також проаналізовано предметну область і додано нову функціональність на основі інтерфейсу `Map` (`TreeMap` та `HashMap`).

| Варіант | Завдання | Спосіб обходу: Задача 1 | Спосіб обходу: Задача 2 | Спосіб обходу: Задача 3 |
| :---: | :---: | :---: | :---: | :---: |
| **2** | **2** | **a (нетипізований ітератор)** | **c (типізований цикл «for-each»)** | **b (типізований ітератор)** |

### Опис предметної області та завдань (Варіант №2):
* **Класи:**
  * **Фірма** (назва, директор, множина відділів `Set<Department>`)
  * **Відділ** (назва, начальник відділу, множина працівників `Set<Employee>`)
  * **Працівник** (ім’я, прізвище, заробітна платня)
* **Базові задачі (адаптовані з `List` на `HashSet`):**
  1. Знайти значення максимальної заробітної платні з усіх працівників, включаючи начальників та директора.  
     *(Метод перегляду: **a** — нетипізований ітератор `Iterator`)*
  2. Визначити відділ, в якому хоча б один зі співробітників отримує заробітну платню вищу за платню свого начальника.  
     *(Метод перегляду: **c** — типізований цикл «for-each»)*
  3. Скласти множину (`Set<Employee>`) усіх співробітників фірми, включаючи начальників та директора.  
     *(Метод перегляду: **b** — типізований ітератор `Iterator<T>`)*
* **Додаткова функціональність на базі `Map`:**
  4. **Розрахунок фонду оплати праці по відділах (`TreeMap<String, Double>`):** відображає пару *«Назва відділу → Сумарна зарплата (начальник + підлеглі)»*, автоматично відсортовану за алфавітом.
  5. **Швидкий пошук посади та відділу працівника (`HashMap<Employee, String>`):** формує асоціативний довідник *«Об’єкт працівника → Посада та відділ»*, який використовує `hashCode()` та `equals()` для пошуку за $O(1)$.

---

## 2. Опис створених класів

1. **`Employee` (Працівник):**
   * *Поля:* незмінні (`final`) поля `firstName`, `lastName`, `salary`.
   * *Методи:* перевизначено `equals(Object o)` та `hashCode()` через `Objects.equals` / `Double.compare` / `Objects.hash`, що дозволяє коректно зберігати працівників у `HashSet` (без дублікатів) і використовувати об’єкт `Employee` як ключ у `HashMap`.
2. **`Department` (Відділ):**
   * *Поля:* `name` (назва відділу), `head` (начальник типу `Employee`), `employees` (`Set<Employee>` на базі `HashSet<>`).
   * *Методи:* `addEmployee(Employee)` перевіряє на `null` і додає працівника до множини; `equals()` та `hashCode()` обчислюються лише за незмінними полями `name` і `head`, щоб додавання працівників у `employees` не змінювало хеш-код відділу після його поміщення в `HashSet<Department>`.
3. **`Firm` (Фірма):**
   * *Поля:* `name` (назва фірми), `director` (`Employee`), `departments` (`Set<Department>` на базі `HashSet<>`).
   * *Методи:* три методи базових задач (`findMaxSalary`, `findDepartmentWithEmployeeEarningMoreThanHead`, `getAllEmployees`) і два методи аналітики на базі `Map` (`getSalaryBudgetByDepartment` з `TreeMap` та `mapEmployeesToPositions` з `HashMap`).
4. **`Main`:**
   * Демонструє роботу всіх задач, перевірку відхилення дублікатів у `HashSet`, підрахунок бюджету в `TreeMap` та пошук працівника за ключем у `HashMap`.

---

## 3. Реалізація завдань варіанта, Set та Map

### Задача 1: Пошук максимальної зарплати (`a` — нетипізований ітератор)
* Початковим максимумом є зарплата директора.
* За допомогою нетипізованого ітератора `Iterator deptIt = departments.iterator();` перебираються відділи з явним приведенням `(Department)`, а внутрішній ітератор `Iterator empIt = dept.getEmployees().iterator();` перевіряє зарплати підлеглих з приведенням `(Employee)`.

### Задача 2: Відділ із зарплатою працівника вищою за начальника (`c` — цикл `for-each`)
* Типізований цикл `for (Department dept : departments)` обходить множину відділів, а `for (Employee emp : dept.getEmployees())` перевіряє кожного працівника без ризику помилки типів.

### Задача 3: Множина всіх співробітників фірми (`b` — типізований ітератор)
* Результат формується у `Set<Employee> allEmployees = new HashSet<>();`.
* Додається директор, а через `Iterator<Department>` та `Iterator<Employee>` додаються всі начальники та підлеглі. Завдяки `HashSet` гарантується відсутність дублікатів.

### Додаткові задачі (`TreeMap` та `HashMap`)
* **`getSalaryBudgetByDepartment()`:** використовує `TreeMap<String, Double>`, тому звіти по відділах автоматично впорядковані за назвою відділу в алфавітному порядку.
* **`mapEmployeesToPositions()`:** використовує `HashMap<Employee, String>`, демонструючи, що за наявності коректних `equals()` і `hashCode()` пошук у карті спрацьовує навіть для нового екземпляра `new Employee("Максим", "Сидоренко", 95000.0)` з тими самими даними.

---

## 4. Код програми

### `Employee.java`
```java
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
```

### `Department.java`
```java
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
```

### `Firm.java`
```java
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
```

### `Main.java`
```java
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
```

---

## 5. Результати виконання

```text
=== Лабораторна робота №8. Колекції. HashSet та Map. Варіант 2 ===
Студент: Березовський Тимур | Група: ЦК-41

Фірма "TechSolutions" (Директор: Олександр Коваленко)
Директор: Олександр Коваленко (120000.0 грн)
Спроба додати дублікат працівника у HashSet: відхилено (дублікат)
Відділи фірми (Set<Department>):
 * Відділ "Відділ розробки" [Начальник: Ігор Мельник, працівників: 3]
 * Відділ "Відділ тестування" [Начальник: Олена Бондаренко, працівників: 2]

1) Максимальна заробітна платня (нетипізований ітератор - a):
   Результат: 120000,00 грн

2) Відділ, де працівник отримує більше за начальника (for-each - c):
   Знайдено відділ: Відділ розробки
   Начальник відділу: Ігор Мельник (85000.0 грн)
   Працівники відділу:
     - Андрій Шевченко (60000.0 грн)
     - Тетяна Кравченко (50000.0 грн)
     - Максим Сидоренко (95000.0 грн) <-- БІЛЬШЕ НІЖ У НАЧАЛЬНИКА

3) Множина всіх співробітників фірми (типізований ітератор - b):
    1. Андрій Шевченко (60000.0 грн)
    2. Тетяна Кравченко (50000.0 грн)
    3. Олена Бондаренко (65000.0 грн)
    4. Дмитро Козак (45000.0 грн)
    5. Юлія Лисенко (48000.0 грн)
    6. Максим Сидоренко (95000.0 грн)
    7. Олександр Коваленко (120000.0 грн)
    8. Ігор Мельник (85000.0 грн)

4) Фонд оплати праці по відділах (TreeMap<String, Double>):
   * Відділ розробки      -> 290000,00 грн
   * Відділ тестування    -> 158000,00 грн

5) Пошук посади та відділу працівника через HashMap<Employee, String>:
   Шукаємо: Максим Сидоренко
   Знайдено в HashMap: Працівник (Відділ розробки)
   Усього записів у довіднику: 8
```

---

## 6. Відповіді на контрольні питання

### 1. Чим інтерфейс `Set` відрізняється від інтерфейсів `Collection` та `List`?
* **`Collection`** — це кореневий інтерфейс ієрархії колекцій (базовий для `List`, `Set`, `Queue`), який задає лише загальні операції (`add`, `remove`, `size`, `contains`, `iterator`) і не регламентує ані порядок, ані унікальність елементів.
* **`List`** — це **впорядкована послідовність**, яка зберігає порядок додавання, дозволяє доступ до елементів за індексом (`get(i)`, `set(i, e)`) і **допускає дублікати**.
* **`Set`** — це **математична множина**, яка успадковує `Collection`, але накладає сувору вимогу **унікальності елементів**: у `Set` не може бути двох елементів `e1` та `e2`, для яких `e1.equals(e2)` (і не більше одного `null`). Доступу за індексом у `Set` немає, а порядок зберігання залежить від конкретної реалізації (`HashSet` не гарантує порядку, `TreeSet` сортує, `LinkedHashSet` зберігає порядок вставки).

---

### 2. Чим `HashSet` відрізняється від `TreeSet`?

| Критерій | `HashSet` | `TreeSet` |
| :--- | :--- | :--- |
| **Внутрішня структура** | Хеш-таблиця (працює на базі `HashMap`) | Червоно-чорне збалансоване дерево (`TreeMap`) |
| **Порядок елементів** | Не гарантований (залежить від хеш-кодів) | Відсортований (природний порядок `Comparable` або `Comparator`) |
| **Швидкодія (`add`, `remove`, `contains`)** | В середньому **$O(1)$** | Гарантовано **$O(\log n)$** |
| **Підтримка `null`** | Дозволяє один `null` | **Заборонено** (викидає `NullPointerException` при порівнянні) |
| **Вимоги до елементів** | Коректні `hashCode()` та `equals()` | Інтерфейс `Comparable` або зовнішній `Comparator` |

---

### 3. Що таке хешування, хеш, хеш-код, хеш-функція?
* **Хешування (Hashing)** — це процес перетворення довільного об’єкта або масиву даних у число фіксованого розміру (зазвичай `int`), що використовується для швидкого пошуку й індексації в хеш-таблицях.
* **Хеш-функція (Hash Function)** — це алгоритм (у Java — метод `hashCode()`), який приймає об’єкт і обчислює для нього ціле число.
* **Хеш (хеш-код, Hash / Hash Code)** — це саме 32-бітне ціле число (`int`), яке повертає хеш-функція як «цифровий відбиток» стану об’єкта.

---

### 4. Яким вимогам має відповідати коректна хеш-функція?
Згідно зі специфікацією контракту `Object.hashCode()` у Java:
1. **Узгодженість при незмінності (Consistency):** якщо стан об’єкта, що бере участь у `equals()`, не змінювався, багаторазовий виклик `hashCode()` в межах одного запуску програми повинен повертати одне й те саме число.
2. **Узгодженість з `equals()`:** якщо `a.equals(b) == true`, то обов’язково має виконуватися `a.hashCode() == b.hashCode()`.
3. **Необов’язковість зворотного твердження:** якщо `a.hashCode() == b.hashCode()`, об’єкти **не зобов’язані** бути рівними за `equals()` (така ситуація називається колізією), але різні хеш-коди для нерівних об’єктів покращують швидкодію.

---

### 5. Які властивості притаманні хорошій хеш-функції?
1. **Детермінованість:** однакові об’єкти завжди дають однаковий хеш-код.
2. **Швидкість обчислення:** обчислення хешу повинно виконуватися швидко — за $O(1)$ або лінійно від розміру ключів, щоб не сповільнювати хеш-таблицю.
3. **Рівномірний розподіл (мінімум колізій):** функція повинна рівномірно «розкидати» різні об’єкти по всьому діапазону `int`, щоб елементи не скупчувалися в одному кошику (*bucket*).
4. **Лавинний ефект (чутливість до малих змін):** мінімальна зміна в даних (наприклад, 1 літери в імені) має суттєво змінювати підсумковий хеш-код.

---

### 6. Яким критеріям мають відповідати об’єкти для того, щоб посилання на них можна було зберігати у `HashSet`?
1. У класі мають бути **коректно перевизначені методи `equals()` та `hashCode()`** (якщо порівняння потрібне за змістом, а не за адресою в пам’яті).
2. Має дотримуватися **контракт між `equals()` і `hashCode()`** (рівні об’єкти дають однаковий хеш-код).
3. Поля об’єкта, що беруть участь в обчисленні `hashCode()` та `equals()`, мають бути **незмінними (immutable)** протягом усього часу перебування об’єкта в `HashSet`.

---

### 7. Які є переваги/недоліки використання `HashSet` у порівнянні з `TreeSet`?
* **Переваги `HashSet`:**
  * Значно вища швидкодія базових операцій (`add`, `contains`, `remove`) — **$O(1)$** проти **$O(\log n)$** у `TreeSet`.
  * Не вимагає реалізації інтерфейсу `Comparable` або створення `Comparator`.
  * Дозволяє зберігати значення `null`.
* **Недоліки `HashSet`:**
  * Елементи зберігаються у довільному (несортованому) порядку.
  * Немає методів навігації по діапазонах (`first()`, `last()`, `subSet()`, `higher()`, `lower()`), які є в `TreeSet`.
  * Споживає трохи більше оперативної пам’яті за рахунок резерву порожніх комірок у внутрішньому масиві кошиків (визначається `load factor`).

---

### 8. Чим поняття `size` відрізняється від `capacity`? Чи може `size` бути більший за `capacity`? Чи може `capacity` бути більший за `size`? Якщо так, то за яких умов?
* **`size`** — це фактична кількість елементів (записів), які зараз знаходяться у колекції.
* **`capacity` (ємність)** — це розмір внутрішнього масиву кошиків (*buckets*), виділеного в пам’яті для зберігання елементів у хеш-таблиці (`HashMap` / `HashSet`, за замовчуванням початкова ємність = `16`).
* **Чи може `size` бути більшим за `capacity`?**
  * За стандартних налаштувань (`loadFactor = 0.75`) — **ні**, оскільки щойно `size` досягає порогу `capacity * loadFactor` (наприклад, `16 * 0.75 = 12`), таблиця автоматично подвоює `capacity` (*rehashing*).
  * Теоретично `size > capacity` може стати можливим лише в екзотичному випадку, якщо вручну передати в конструктор `loadFactor > 1.0f` (наприклад, `new HashSet<>(16, 2.0f)`), коли в кошиках накопичуватимуться ланцюжки або дерева колізій до моменту перехешування.
* **Чи може `capacity` бути більшим за `size`?**
  * **Так, майже завжди.** У порожньому `new HashSet<>()` `size == 0`, а `capacity == 16`. Так само `capacity` завжди більша за `size` одразу після розширення масиву або після видалення частини елементів (при видаленні `size` зменшується, а `capacity` не стискається).

---

### 9. Що таке `load factor` та на що і як він впливає?
**`load factor` (коефіцієнт завантаження)** — це число від `0` до `1` (у Java за замовчуванням **`0.75f`**), яке визначає, наскільки може заповнитися хеш-таблиця, перш ніж відбудеться її автоматичне розширення (збільшення `capacity` вдвічі та перехешування всіх елементів). Поріг обчислюється як `threshold = capacity * loadFactor`.

**На що впливає:** це компроміс між **пам’яттю** та **швидкістю**:
* **Малий `load factor` (наприклад, `0.25`):** таблиця розширюється дуже рано, колізій мало, пошук швидкий, але багато пам’яті витрачається даремно на порожні кошики й часті перехешування.
* **Великий `load factor` (наприклад, `0.9` або `1.0`):** пам’ять економиться, але різко зростає кількість колізій, через що пошук сповільнюється. Стандартне значення `0.75` є оптимальним балансом.

---

### 10. Що таке асоціативний масив? Чим ключ відрізняється від значення?
**Асоціативний масив (Map / словник)** — це структура даних, яка зберігає набір пар вигляду **«ключ — значення» (`<K, V>`)**, де доступ до елемента здійснюється не за числовим індексом `0, 1, 2...`, а за довільним об’єктом-ключем.

| Характеристика | Ключ (`Key`) | Значення (`Value`) |
| :--- | :--- | :--- |
| **Призначення** | Унікальний ідентифікатор запису (адреса для пошуку) | Дані, які асоційовані з цим ключем |
| **Унікальність** | Усі ключі в межах однієї `Map` строго **унікальні** | Значення можуть **повторюватися** |
| **Вимоги до незмінності** | У `HashMap` ключі повинні бути незмінними з коректними `hashCode`/`equals` | Жодних вимог до `hashCode`/`equals` чи незмінності немає |

---

### 11. Чи може в асоціативному масиві зберігатись кілька однакових ключів або однакових значень?
* **Кілька однакових ключів — НІ.** Ключі у `Map` утворюють множину (`keySet()`) і є унікальними. При виклику `map.put(key, newValue)` з ключем, що вже існує в карті, старе значення **перезаписується** новим (і метод повертає попереднє значення).
* **Кілька однакових значень — ТАК.** Різні унікальні ключі можуть посилатися на однакові за змістом або навіть на один і той самий об’єкт-значення.

---

### 12. До яких наслідків може привести зберігання неімутабельних (змінних) об’єктів у `HashSet`, у `HashMap` в якості ключа та у `HashMap` в якості значення?
* **У `HashSet` або у `HashMap` в якості ключа (КРИТИЧНА ПРОБЛЕМА):**  
  Коли об’єкт додається в `HashSet` або як ключ у `HashMap`, його поточний `hashCode()` визначає номер кошика (*bucket*), куди покладено посилання. Якщо після цього змінити поле об’єкта, що впливає на `hashCode()` та `equals()`:
  1. Хеш-код об’єкта зміниться, але сам об’єкт фізично залишиться лежати в старому кошику.
  2. Методи `contains(obj)`, `get(obj)` або `remove(obj)` шукатимуть його вже в **новому кошику** і **не зможуть знайти** (повернуть `false` або `null`).
  3. Об’єкт стане «загубленим» у колекції — його неможливо буде видалити через `remove()`, що також може призвести до витоку пам’яті або появи дублікатів у `HashSet`.
* **У `HashMap` в якості значення (БЕЗПЕЧНО):**  
  Пошук і розміщення запису в хеш-таблиці залежать **виключно від ключа**. Зміна полів у об’єкті-значенні ніяк не впливає на коректність роботи `HashMap` і не ламає пошук за ключем.

---

### 13. Чи можуть об’єкти без інтерфейсу `Comparable` зберігатись у `TreeMap`?
* **Як ключі у `TreeMap` за замовчуванням (`new TreeMap<>()`):** **НІ.** При спробі додати ключ без реалізованого інтерфейсу `Comparable` `TreeMap` не знатиме, як впорядкувати вузли дерева, і негайно викине виключення **`ClassCastException`**.
* **Як ключі з використанням `Comparator`:** **ТАК.** Якщо під час створення передати зовнішній компаратор — `new TreeMap<>(customComparator)`, то ключі не зобов’язані реалізовувати `Comparable`.
* **Як значення (`Value`) у `TreeMap`:** **ТАК, завжди.** `TreeMap` сортує лише ключі, тому до значень вимога `Comparable` не висувається.

---

### 14. Чи можуть об’єкти без інтерфейсу `Comparable` зберігатись у `HashMap`? Чи взагалі впливає на щось наявність у об’єктів інтерфейсу `Comparable` при зберіганні у `HashMap`?
* **Чи можуть зберігатися?** **ТАК, без обмежень** (як ключі і як значення). Для роботи `HashMap` потрібні лише `hashCode()` та `equals()`, а сортування не виконується.
* **Чи впливає наявність `Comparable` у ключів на роботу `HashMap`?**  
  У звичайних умовах — **ні**. Проте починаючи з **Java 8**, коли в одному кошику (*bucket*) накопичується занадто багато колізій (`TREEIFY_THRESHOLD = 8` при ємності таблиці $\ge 64$), `HashMap` перебудовує зв’язаний список цього кошика у збалансоване червоно-чорне дерево, щоб гарантувати пошук за $O(\log n)$ замість $O(n)$. Якщо ключі мають однакові хеш-коди і при цьому реалізують інтерфейс `Comparable`, `HashMap` використовує метод `compareTo()` для впорядкування вузлів у цьому дереві колізій. Якщо `Comparable` не реалізований, `HashMap` все одно працює коректно, використовуючи запасний спосіб порівняння (*tie-breaker*) через `System.identityHashCode()`.

---

## 7. Висновки

1. Вивчено принципи роботи інтерфейсів `Set` та `Map`, їх реалізації `HashSet`, `HashMap` та `TreeMap`, а також контракт методів `equals()` і `hashCode()`.
2. Проєкт із попередньої лабораторної роботи успішно перенесено зі списків `List` на множини `HashSet` із збереженням усіх способів обходу колекцій за Варіантом №2 (`a`, `c`, `b`).
3. У класах `Employee` та `Department` коректно перевизначено `equals()` та `hashCode()` за незмінними полями, що забезпечило фільтрацію дублікатів у `HashSet` та стабільну роботу пошуку в `HashMap`.
4. Реалізовано додаткову предметну аналітику з використанням `TreeMap` (впорядкований звіт фонду оплати праці по відділах) та `HashMap` (швидкий пошук посади за об’єктом працівника).
