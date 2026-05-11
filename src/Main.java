

public class Main {
    public static void main(String[] args) {
        EmployeeBook book = new EmployeeBook();

        Employee [] employees = new Employee[] {
                new Employee(1,"Иванов Иван Иванович", 1, 350),
                new Employee(2, "Петров Петр Петрович", 2, 100),
                new Employee(3, "Солнцев Игорь Васильевич", 3, 150),
                new Employee(4, "Щукин Андрей Петрович", 4, 400),
                new Employee(5, "Астафьев Алексей Владимирович", 5, 300),
                new Employee(6, "Круглова Мария Валерьевна", 1, 200),
                new Employee(7, "Краснова Нина Игоревна", 2, 100),
                new Employee(8, "Хромова Инна Георгиевна", 2, 200),
                new Employee(9, "Варова Надежда Анатольевна", 4, 250),
                new Employee(10, "Варова Надежда Анатольевна", 4, 250),
                new Employee(11, "Пронин Владимир Петрович", 5, 450)
        };


        System.out.println(" Добавление сотрудников:");
        for (int i = 1; i <= 11 ; i++) {
            int id = 0;
            String name = "Сотрудник" + i;
            int dept = (i % 5) + 1; //отдел 1 ...5
            int salary = 50 + (i * 30) % 401; //диапазон зп 50 .. 450
            Employee emp = new Employee(id, name, dept, salary);
            boolean added = book.addEmployee(emp);
            System.out.printf("Добавление ", name, emp.getId(), added, "успешно",
                    "не удалось (нет места)");
        }
        System.out.println("\n 1.Список всех сотрудников");
        book.printAllEmployees();

        System.out.println("\n 2.Средняя зарплата");
        System.out.printf("\n 2.Средняя зарплата: %/2f%n", book.getAverageSalary());

        System.out.println("\n 3.Налоги");
        book.printTaxes("PROPORTIONAL");
        book.printTaxes("PROGRESSIVE");

        System.out.println("\n 4.Индексация отела 2 на 10%");
        book.indexSalaryByDepartament(2, 10);
        book.printAllEmployees(); //изменения

        System.out.println("\n 5.Поиск первого сотрудника отдела 3 с зарплатой > 300");
        book.findFirstEmployeeBySalaryGreaterThan(3, 300);

        System.out.println("\n 6.Первые 3 сотрудника с зарплатой < 200");
        book.printFirstEmployeeWithSalaryLessThan(200, 3);

        System.out.println("\n 7.Есть ли сотрудник с такой же зарплатой?");
        Employee testEmp1 = new Employee(2,"Тест", 1, 350);//зп 350
        System.out.println("\n Сотрудник с зарплатой 350 есть?");
        book.containsEmployeeBySalary(testEmp1);

        Employee testEmp2 = new Employee(2, "Тест", 2, 999);
        System.out.println("\n Сотрудник с зарплатой 999 есть?");
        book.containsEmployeeBySalary(testEmp2);

        System.out.println("\n 8.Поиск по id");
        Employee byId = book.getEmployeeById(3);
        if (byId != null) {
            System.out.println("Найден по id=3: "  + byId);
        } else {
            System.out.println("Сотрудник не найден");
        }
        Employee byIdNotFound = book.getEmployeeById(100);
        System.out.println("Поиск по id=100: " + (byIdNotFound == null ? "null" : byIdNotFound));

        System.out.println("\n Edge-case: пустой EmployeeBook");
        EmployeeBook emptyBook = new EmployeeBook();
        System.out.printf("Средняя зарплата: ", emptyBook.getAverageSalary());
        emptyBook.printTaxes("PROPORTIONAL");
        emptyBook.findFirstEmployeeBySalaryGreaterThan(1, 100);
        emptyBook.printFirstEmployeeWithSalaryLessThan(500, 2);
    }
}