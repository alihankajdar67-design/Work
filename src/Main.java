public class Main {
    public static void main(String[] args) {
        Employee[] employees = new Employee[3];

        employees[0] = new Employee();
        employees[0].setFirstName("Emma");
        employees[0].setLastName("Wilson");
        employees[0].setSalary(500000);

        employees[1] = new Employee("Nariman", "Serik", 600000);

        employees[2] = new Employee();
        employees[2].setFirstName("Zhaiyk");
        employees[2].setLastName("Arman");
        employees[2].setSalary(550000);

        for (int i = 0; i < employees.length; i++) {
            System.out.println(employees[i]);
        }
    }

}