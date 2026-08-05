public class EmployeeBook {

    Employee[] emp;

    public EmployeeBook(Employee[] emp) {

        this.emp = new Employee[emp.length];

        for (int i = 0; i < emp.length; i++) {

            this.emp[i] = emp[i];
        }
    }

    public void printList() {

        for (Employee unit : this.emp) {

            if (unit != null) {
                System.out.println(unit.toString());
            }
        }
    }

    public int averageValue() {

        int average;
        int count = 0;
        int salary = 0;

        for (int i = 0; i < this.emp.length; i++) {

            if (this.emp[i] == null) {
                break;
            } else count++;
            salary = salary + this.emp[i].getSalary();

        }


        average = salary / count;

        //System.out.println("count = " + average);

        return average;
    }

    public void taxes(String tax) {

        double[] resalt = new double[emp.length];

        switch (tax) {
            case "PROPORTIONAL":
                System.out.println("\nPROPORTIONAL:");
                for (int i = 0; i < this.emp.length; i++) {

                    if (this.emp[i] != null) {
                        resalt[i] = this.emp[i].getSalary() * 13 / 100;
                        System.out.println(this.emp[i].getId() + ". зп = " + this.emp[i].getSalary() + ". 13% налог: " + resalt[i]);
                    }
                }

                break;
            case "PROGRESSIVE":
                System.out.println("\nPROPORTIONAL:");
                for (int i = 0; i < this.emp.length; i++) {

                    if (this.emp[i] != null) {
                        if (this.emp[i].getSalary() < 150_000) {
                            resalt[i] = this.emp[i].getSalary() * 13 / 100;
                            System.out.println(this.emp[i].getId() + ". зп = " + this.emp[i].getSalary() + ". 13% налог: " + resalt[i]);


                        } else if (this.emp[i].getSalary() < 350_000) {

                            resalt[i] = this.emp[i].getSalary() * 17 / 100;
                            System.out.println(this.emp[i].getId() + ". зп = " + this.emp[i].getSalary() + ". 17% налог: " + resalt[i]);


                        } else {

                            resalt[i] = this.emp[i].getSalary() * 21 / 100;
                            System.out.println(this.emp[i].getId() + ". зп = " + this.emp[i].getSalary() + ". 21% налог: " + resalt[i]);


                        }
                    }
                }

                break;
        }
    }


    public void indexation(int department, int percent) {

        for (int i = 0; i < this.emp.length; i++) {

            if (this.emp[i] != null) {
                if (this.emp[i].getDepartment() != department) {
                    System.out.println(this.emp[i].getId() + ". отлел: " + this.emp[i].getDepartment() + " - " + this.emp[i].getSalary() + " руб.");
                    continue;
                }

                System.out.println(this.emp[i].getId() + ". отлел: " + this.emp[i].getDepartment() + ":");
                System.out.println("старая зарплата: " + this.emp[i].getSalary() + " руб.");
                this.emp[i].setSalary(this.emp[i].getSalary() + this.emp[i].getSalary() * percent / 100);
                System.out.println("новая зарплата: " + this.emp[i].getSalary() + " руб. (+" + percent + "%)");


            }

        }

    }

    public void biggerSalary(int department, int baseSalary) {

        boolean checkSalary = true; // проверяем, что такая зп существует

        for (int i = 0; i < this.emp.length; i++) {

            if ((this.emp[i] != null) && (this.emp[i].getDepartment() == department) && (this.emp[i].getSalary() > baseSalary)) {
                this.emp[i].printShortInfo();
                checkSalary = false;
                break;
            }
        }

        if (checkSalary) System.out.println("Такая зарплата отсутствует");
    }

    public void smallestSalary(int wage, int employeeNumber) { //цифра зарплаты wage и сколько сотрудников employeeNumber вывести на экран

        int count = 0; // счетаем тех, у кого зп меньше wage
        int i = 0; // счетчик массива


        while (i < this.emp.length) {
            if ((this.emp[i] != null) && (this.emp[i].getSalary() < wage)) {
                this.emp[i].printShortInfo();
                count++;
                if (count == employeeNumber) break;
            }
            i++;
        }


        if (count == 0) System.out.println("Такие сотрудники отсутствуют");
    }

    public boolean eqEmployee(Employee baseEmp) {

        int i = 0;

        for (; i < this.emp.length; ) {

            if (this.emp[i] != null) {
                if (this.emp[i].equals(baseEmp)) {
                    break;
                }
            }
            i++;

        }

        return this.emp[i].equals(baseEmp);
    }

    public boolean newEmployee(Employee newEmp) {

        boolean check = false;
        for (int i = 0; i < this.emp.length; i++) {
            if (this.emp[i] == null) {
                this.emp[i] = newEmp;
                check = true;
                System.out.println("добавлен новый сотрудник:");
                System.out.println(this.emp[i].toString());
                break;
            }
        }

        return check;

    }

    public Employee findId(int id) {

        Employee result = null;

        for (int i = 0; i < this.emp.length; i++) {

            if ((this.emp[i] != null) && (this.emp[i].getId() == id)) {

                result = this.emp[i];
                break;
            } else if (this.emp[i] == null) {
                result = null;

            }

        }

        return result;
    }
}



