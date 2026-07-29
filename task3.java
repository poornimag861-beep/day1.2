class Employee {

    int employeeId;
    String employeeName;
    double salary;

    Employee(int id, String name, double salary) {
        employeeId = id;
        employeeName = name;
        this.salary = salary;
    }

    void displayEmployee() {
        System.out.println("ID: " + employeeId);
        System.out.println("Name: " + employeeName);
        System.out.println("Salary: " + salary);
    }
}


class Developer extends Employee {

    String programmingLanguage;

    Developer(int id, String name, double salary, String language) {
        super(id, name, salary);
        programmingLanguage = language;
    }

    void displayDeveloper() {
        displayEmployee();
        System.out.println("Language: " + programmingLanguage);
    }
}


public class task3 {
    public static void main(String[] args) {

        Developer d =
                new Developer(1, "John", 60000, "Java");

        d.displayDeveloper();
    }
}