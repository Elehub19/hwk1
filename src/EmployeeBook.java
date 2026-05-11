public class EmployeeBook {
    private final Employee[] employees = new Employee[10];

    public void printAllEmployees() {
        System.out.println("1.Список всех сотрудников");
        for (Employee emp : employees) {
            if (emp != null) {
                System.out.println(emp);
            }
        }
    }

    public double getAverageSalary() {
        int count = 0;
        int sum = 0;
        for (Employee emp : employees) {
            if (emp == null) break;
            count++;
            sum = sum + emp.getSalary();
        }
        //int count = 0;
        //int sum = 0;
        //for (Employee emp : employees) {
            //if (emp != null) ;
            //{
              //  count++;
              //  sum = sum + emp.getSalary();
           // }
      //  }
       return count == 0 ? 0 : (double) sum / count;
    }

    public void printTaxes(String type) {
        double totalTax = 0.0;
        for (Employee emp : employees) {
            if (emp == null) continue;
            int salary = emp.getSalary();
            double taxRate = switch (type.toUpperCase()) {
                case "PROPORTIONAL" -> 0.13;
                case "PROGRESSIVE" -> {
                    if (salary < 150) yield 0.13;
                    else if (salary <= 350) yield 0.17;
                    else yield 0.21;
                }
                default -> throw new IllegalArgumentException("Неверный тип налога: " + type);
            };
            totalTax += salary * taxRate;
        }
        System.out.printf("Сумма налогов(система %s: %.2f5n", type.toUpperCase(), totalTax);
    }

    public void indexSalaryByDepartament(int departament, int percent) {
        for (Employee emp : employees) {
            if (emp == null) continue;
            if (emp.getDepartament() != departament) continue;
            int newSalary = emp.getSalary() * (100 + percent) / 100;
            emp.setSalary(newSalary);
        }
        System.out.printf("Зарплаты сотрудников отдела %d проиндексированы на  %d%%n", departament, percent);
    }

    public void findFirstEmployeeBySalaryGreaterThan(int departament, int wage) {
        for (int i = 0; i < employees.length; i++) {
            Employee emp = employees[i];
            if (emp != null && emp.getDepartament() == departament && emp.getSalary() > wage) {
                System.out.printf("Найден сотрудник (индекс %d): ", i);
                emp.printShortInfo();
                return;
            }
        }
        System.out.printf("В отделе %d нет сотрудников с зарплатой > %d%n): ", departament, wage);
    }

    public void printFirstEmployeeBySalaryGreaterThan(int wage, int employeeNumber) {
        int found = 0;
        int index = 0;
        while (index < employees.length && found < employeeNumber) {
            Employee emp = employees[index];
            if (emp != null && emp.getSalary() < wage) {
                System.out.printf("%d/ ", found + 1);
                emp.printShortInfo();
                found++;
            }
            index++;
        }
        if (found == 0) {
            System.out.println("Сотрудников с зарплатой меньше " + wage + " не найдено. ");
        }
    }

    public boolean containsEmployeeBySalary(Employee employee) {
        for (Employee emp : employees) {
            if (emp != null && emp.equals(employee)) {
                return true;
            }
        }
        return false;
    }

    public boolean addEmployee(Employee employee) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = employee;
                return true;
            }
        }
        return false;
    }

    public Employee getEmployeeById(int id) {
        for (Employee emp : employees) {
            if (emp != null && emp.getId() == id) {
                return emp;
            }
        }
        return null;
    }

    public void printFirstEmployeeWithSalaryLessThan(int i, int i1) {
    }
}
    
