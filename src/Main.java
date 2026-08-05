import java.util.Random;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("\n----------1-3.  Создать класс Employee Ф. И. О., отдел, зарплата, id ------------");
        System.out.println("done");

        Employee emp1 = new Employee("Васнецов Виктор Михайлович", 1, 450_000);
        Employee emp2 = new Employee("Шишкин Иван Иванович", 2, 300_000);
        Employee emp3 = new Employee("Саврасов Алексей Кондратьевич", 2, 300_000);
        Employee emp4 = new Employee("Брюллов Карл Павлович", 3, 450_000);
        Employee emp5 = new Employee("Суриков Василий Иванович", 4, 200_000);
        Employee emp6 = new Employee("Айвазовский Иван Константинович", 5, 50_000);
        Employee emp7 = new Employee("Левитан Исаак Ильич", 1, 150_000);
        Employee emp8 = new Employee("Куинджи Архип Иванович", 2, 250_000);
        Employee emp9 = new Employee("Врубель Михаил Александрович", 1, 400_000);
        Employee emp10 = new Employee("Репин Илья Ефимович", 4, 450_000);


        System.out.println("\n----------4.  в классе Employee создать геттеры и сеттеры ------------");

        System.out.println("id_" + emp3.getId() + ". " + emp3.getName() + " " + emp3.getDepartment() + " " +  emp3.getSalary() + " руб. ");
        emp3.setSalary(50_000);
        emp3.setDepartment(1);
        System.out.println("\nsetSalary - 50000 руб. и setDepartment - 1 :");
        System.out.println("id_" + emp3.getId() + ". " + emp3.getName()  + " " +  emp3.getDepartment()  + " " +  emp3.getSalary()+ " руб. ");


        System.out.println("\n----------5.  в классе Employee метод equals------------");

        System.out.println("emp1.equals(emp1) = " + emp1.equals(emp1));
        System.out.println("emp1.equals(null) = " + emp1.equals(null));
        System.out.println("emp1.equals(emp2) = " + emp1.equals(emp2));

       System.out.println("\n----------6.  в классе Employee метод toString и printShortInfo------------");


        System.out.println("toString(): \n" + emp3.toString());
        System.out.println("\n" + emp4.toString());

        System.out.println("printShortInfo(): ");
        emp1.printShortInfo();
        emp8.printShortInfo();
        emp10.printShortInfo();


        System.out.println("\n----------7. Создайте класс EmployeeBook------------");
        Employee [] empArray = new Employee[10];
        empArray[0] = emp1;
        empArray[1] = emp2;//null;
        empArray[2] = emp3;
        empArray[3] = emp4;
        empArray[4] = emp5;
        empArray[5] = emp6;
        empArray[6] = null;
        empArray[7] = emp8;
        empArray[8] = emp9;
        empArray[9] = null;
        EmployeeBook eBook1 = new EmployeeBook(empArray);
        System.out.println("done");

        System.out.println("\n----------8.1. список всех сотрудников------------");
        eBook1.printList();

        System.out.println("\n----------8.2. среднее значение зарплат------------");
        System.out.println(eBook1.averageValue()+ " руб.");

        System.out.println("\n-------------------8.3. налог ----------------------");
        eBook1.taxes("PROPORTIONAL");
        eBook1.taxes("PROGRESSIVE");

        System.out.println("\n----------8.4. индексация  зарплат------------");
        eBook1.indexation(2,1);

        System.out.println("\n----------8.5. зарплата больше указанной------------");
        eBook1.biggerSalary(4, 400_000);

        System.out.println("\n----------8.6. зарплата меньше указанной------------");
        eBook1.smallestSalary(450_000, 2);

        System.out.println("\n----------8.7. сравнение по зарплате------------");
        System.out.println(eBook1.eqEmployee( emp6));

        System.out.println("\n---------- 9.  новый сотрудник------------");
        Employee emp11 = new Employee("Поленов Василий Дмитриевич", 5, 200_000);

        if (!eBook1.newEmployee(emp11))  System.out.println("свободных ячеек нет");



        System.out.println("\n---------- 10.  метод для получения сотрудника по id------------");
        // eBook1.findId(4);

        System.out.println(eBook1.findId(5));

        System.out.println("\n---------- 11. новый объект класса EmployeeBook------------");

        //Employee[] sourceArray = new Employee [11];
        //for (int i = 0; i < sourceArray.length; i++) {
        //
        //}

        Employee[] empArray2 = new Employee [11];
        EmployeeBook eBook2 = new EmployeeBook (empArray2);

        String [] namesArr = new String [11];

        namesArr[0] = "Светлов М.А.";
        namesArr[1] = "Полянина Ю.В.";
        namesArr[2] = "Иванов А.С.";
        namesArr[3] = "Петрова Е.В.";
        namesArr[4] = "Сидоров Д.Н.";
        namesArr[5] = "Кузнецова О.А.";
        namesArr[6] = "Смирнов И.В.";
        namesArr[7] = "Волкова Н.П.";
        namesArr[8] = "Морозов С.А.";
        namesArr[9] = "Фёдорова Т.М.";
        namesArr[10] = "Орлов В.К.";


        Random random = new Random();


        for (int i = 0; i < empArray2.length; i++) {
            empArray2[i] =  new Employee( namesArr[i], (random.nextInt(5) + 1), (random.nextInt(400_000) + 50_000));
            eBook2.newEmployee(empArray2[i]);

        }










    }
}