

public class Employee {
    private  static  int counter = 1;
    private final  int id;
    private final String fullName;
    private  int departament;
    private  int salary;

    //public Employee( int id, String fullName, int departament, int salary) {
      // this.id = counter++;
      //this.fullName = fullName;
       //setDepartament(departament);
       //setSalary(salary);
   // }

    public  Employee(int id, String fullName, int departament, int salary)  {
        this.id = id;
        this.fullName = fullName;
        this.departament = departament;
        this.salary = salary;
    }


    public int getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public int getDepartament() {
        return departament;
    }

    public int getSalary() {
        return salary;
    }

    public void setDepartament(int departament) {
        if (departament < 1 || departament > 5) {
            throw new IllegalArgumentException("Отдел должен быть от 1 до 5");
        }
        this.departament = departament;
    }

    public void setSalary(int salary) {
        if (salary < 50 || salary > 450) {
            throw new IllegalArgumentException("Зарплата должна быт от 50 до 450");
        }
        this.salary = salary;
    }
    //@Override
    //public boolean equals(Object obj) {
       // if (this == obj) return true;
       // if (obj == null || getClass() != obj.getClass()) return  false;
       // Employee employee = (Employee) obj;
       // return  salary == employee.salary;
   // }
    //@Override
    //public int hashCode() {
      //  return Object.hash(salary);
    //}
    @Override
    public  String toString() {
        return String.format("ID: %id | ФИО: %S | Отдел: %d | Зарплата: %d",
                id, fullName, departament,salary);
    }
    public void printShortInfo() {
        System.out.printf("ФИО: %s, Зарплата: %d%n", fullName, salary);
    }
}
