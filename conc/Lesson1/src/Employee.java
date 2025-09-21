public abstract class Employee {
    private final String name;
    private double salary;

    public String getName() {
        return this.name;
    }

    public abstract double getSalary();

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public void raiseSalary(double percentage) {
        this.salary = this.salary * percentage;
    }
}
