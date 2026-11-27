package ThucHanhEmployee;
abstract class Employee {
    protected String name;
    protected int age;

    public Employee(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public abstract double calculateSalary();

    public void display() {
        System.out.printf("%-10s | Tuoi: %d | Luong: %.2f%n", name, age, calculateSalary());
    }
}

class OfficeEmployee extends Employee {
    private static final double DAILY_RATE = 100;
    private int workingDays;

    public OfficeEmployee(String name, int age, int workingDays) {
        super(name, age);
        this.workingDays = workingDays;
    }

    @Override
    public double calculateSalary() {
        return workingDays * DAILY_RATE;
    }
}

class TechnicalEmployee extends Employee {
    private int workingHours;
    private double hourlyRate;

    public TechnicalEmployee(String name, int age, int workingHours, double hourlyRate) {
        super(name, age);
        this.workingHours = workingHours;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return workingHours * hourlyRate;
    }
}

class baitap1 {
    public static void main(String[] args) {
        Employee[] list = {
                new OfficeEmployee("An", 30, 22),
                new TechnicalEmployee("Binh", 28, 160, 15),
                new OfficeEmployee("Cuong", 35, 20),
                new TechnicalEmployee("Dung", 26, 150, 20)
        };

        for (Employee e : list) {
            e.display();
        }
    }
}