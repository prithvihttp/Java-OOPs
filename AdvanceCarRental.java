package OOPs;

import java.util.*;

class Car {
    private String carId;
    private String carNumber; // e.g., plate or model identifier
    private String brand;
    private double basePricePerDay;
    private boolean isAvailable;

    // Constructor
    public Car(String carId, String carNumber, String brand, double basePricePerDay) {
        this.carId = carId;
        this.carNumber = carNumber;
        this.brand = brand;
        this.basePricePerDay = basePricePerDay;
        this.isAvailable = true; // default to available when created
    }

    public String getCarId() {
        return carId;
    }

    public String getCarNumber() {
        return carNumber;
    }

    public String getBrand() {
        return brand;
    }

    public double calculatePrice(int rentalDays) {
        return basePricePerDay * rentalDays;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void rent() {
        isAvailable = false;
    }

    public void returnCar() {
        isAvailable = true;
    }

    @Override
    public String toString() {
        return carId + " - " + carNumber + " (" + brand + ") - $" + String.format("%.2f", basePricePerDay) + "/day"
                + (isAvailable ? " [Available]" : " [Rented]");
    }
}

class Customer {
    private String customerId;
    private String name;

    public Customer(String customerId, String name) {
        this.customerId = customerId;
        this.name = name;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }
}

class Rental {
    private Car car;
    private Customer customer;
    private int days;

    public Rental(Car car, Customer customer, int days) {
        this.car = car;
        this.customer = customer;
        this.days = days;
    }

    public Car getCar() {
        return car;
    }

    public Customer getCustomer() {
        return customer;
    }

    public int getDays() {
        return days;
    }
}

class CarRentalSystem {
    private List<Car> cars;
    private List<Customer> customers;
    private List<Rental> rentals;
    private Scanner scanner;

    public CarRentalSystem() {
        cars = new ArrayList<>();
        customers = new ArrayList<>();
        rentals = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    public void addCar(Car car) {
        cars.add(car);
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public void rentCar(Car car, Customer customer, int days) {
        if (car.isAvailable()) {
            car.rent();
            rentals.add(new Rental(car, customer, days));
        } else {
            System.out.println("Car is not available for rent.");
        }
    }

    public void returnCar(Car car) {
        car.returnCar();
        Rental rentalToRemove = null;
        for (Rental rental : rentals) {
            if (rental.getCar() == car) {
                rentalToRemove = rental;
                break;
            }
        }
        if (rentalToRemove != null) {
            rentals.remove(rentalToRemove);
        }
    }

    private String generateCustomerId() {
        return "CUS" + (customers.size() + 1);
    }

    public void menu() {
        while (true) {
            System.out.println("\n===== Car Rental System =====");
            System.out.println("1. Rent a Car");
            System.out.println("2. Return a Car");
            System.out.println("3. List Cars");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            if (choice == 1) {
                System.out.println("\n== Rent a Car ==\n");
                System.out.print("Enter your name: ");
                String customerName = scanner.nextLine().trim();

                System.out.println("\nAvailable Cars:");
                for (Car car : cars) {
                    if (car.isAvailable()) {
                        System.out.println(car.toString());
                    }
                }

                System.out.print("\nEnter the car ID you want to rent: ");
                String carId = scanner.nextLine().trim();

                System.out.print("Enter the number of days for rental: ");
                int rentalDays;
                try {
                    rentalDays = Integer.parseInt(scanner.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number of days. Rental canceled.");
                    continue;
                }

                Car selectedCar = null;
                for (Car car : cars) {
                    if (car.getCarId().equalsIgnoreCase(carId) && car.isAvailable()) {
                        selectedCar = car;
                        break;
                    }
                }

                if (selectedCar != null) {
                    Customer newCustomer = new Customer(generateCustomerId(), customerName);
                    addCustomer(newCustomer);

                    double totalPrice = selectedCar.calculatePrice(rentalDays);
                    System.out.println("\n== Rental Information ==\n");
                    System.out.println("Customer ID: " + newCustomer.getCustomerId());
                    System.out.println("Customer Name: " + newCustomer.getName());
                    System.out.println("Car: " + selectedCar.getCarNumber() + " (" + selectedCar.getBrand() + ")");
                    System.out.println("Rental Days: " + rentalDays);
                    System.out.printf("Total Price: $%.2f%n", totalPrice);

                    System.out.print("\nConfirm rental (Y/N): ");
                    String confirm = scanner.nextLine().trim();

                    if (confirm.equalsIgnoreCase("Y")) {
                        rentCar(selectedCar, newCustomer, rentalDays);
                        System.out.println("\nCar rented successfully.");
                    } else {
                        System.out.println("\nRental canceled.");
                    }
                } else {
                    System.out.println("\nInvalid car selection or car not available for rent.");
                }

            } else if (choice == 2) {
                System.out.println("\n== Return a Car ==\n");
                System.out.print("Enter the car ID you want to return: ");
                String carId = scanner.nextLine().trim();

                Car carToReturn = null;
                for (Car car : cars) {
                    if (car.getCarId().equalsIgnoreCase(carId) && !car.isAvailable()) {
                        carToReturn = car;
                        break;
                    }
                }

                if (carToReturn != null) {
                    Customer renter = null;
                    for (Rental rental : rentals) {
                        if (rental.getCar() == carToReturn) {
                            renter = rental.getCustomer();
                            break;
                        }
                    }

                    if (renter != null) {
                        returnCar(carToReturn);
                        System.out.println("Car returned successfully by " + renter.getName());
                    } else {
                        // No rental info found, but we'll mark it returned anyway
                        carToReturn.returnCar();
                        System.out.println("Car returned successfully. (No rental record found.)");
                    }
                } else {
                    System.out.println("Invalid car ID or car is not currently rented.");
                }

            } else if (choice == 3) {
                System.out.println("\n== All Cars ==\n");
                for (Car car : cars) {
                    System.out.println(car.toString());
                }
            } else if (choice == 4) {
                break;
            } else {
                System.out.println("Invalid choice. Please enter a valid option.");
            }
        }

        System.out.println("\nThank you for using the Car Rental System!");
    }
}

public class AdvanceCarRental {
    public static void main(String[] args) {
        CarRentalSystem rentalSystem = new CarRentalSystem();

        // Arguments: (carId, carNumber/model, brand, basePricePerDay)
        Car car1 = new Car("C001", "Camry", "Toyota", 60.0);
        Car car2 = new Car("C002", "Accord", "Honda", 70.0);
        Car car3 = new Car("C003", "Thar", "Mahindra", 150.0);

        rentalSystem.addCar(car1);
        rentalSystem.addCar(car2);
        rentalSystem.addCar(car3);

        rentalSystem.menu();
    }
}