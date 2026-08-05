import java.util.Objects;

public class Employee {

    private String name; // Ф.И.О.
    private int department; // от 1 до 5
    private int salary; // от 50 до 450 т.р
    private int id; // номер сотрудника в базе

    private static int counter = 0; // переменная-счетчик

    public Employee(String name, int department, int salary) {

        this.name = name;
        this.department = department;
        this.salary = salary;

        counter++;
        this.id = counter;
    }

    public String getName() {
        return this.name;
    }

    public int getDepartment() {
        return this.department;
    }

    public int getSalary() {
        return salary;
    }

    public int getId() {
        return id;
    }

    public void setDepartment(int department) {
        this.department = department;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) return true;

        if ((obj == null) || (this.getClass() != obj.getClass())) {
            return false;
        }

        Employee emp = (Employee) obj;

        return this.salary == emp.salary;
    }

    @Override
    public String toString() {
        return "id_" + this.getId() + ".\nФ.И.О: " + this.getName() + ",\nотдел: " + this.getDepartment() + ", \nзарплата: " + this.getSalary() + " руб. \n";
    }

    public void printShortInfo() {
        System.out.printf("Ф.И.О: " + this.getName() + " - зарплата: " + this.getSalary() + " руб. \n");
    }

}
