public class Main {
    public static void main(String[] args) {
        Employee employee = new Employee("Bob", 500);
        System.out.println(employee.getName());
        System.out.println(employee.getSalary());

        employee.raiseSalary(1.1);
        System.out.println(employee.getSalary());
    }
}