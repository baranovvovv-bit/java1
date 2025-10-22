import java.util.Calendar;

public class Main {
    public static void main(String[] args) {
        // Тестовые данные
        Car[] cars = {
            new Car(1, "Toyota", "Camry", 2015, "Black", 25000, "AB123CD"),
            new Car(2, "Honda", "Civic", 2019, "White", 22000, "EF456GH"),
            new Car(3, "Toyota", "Corolla", 2010, "Red", 20000, "IJ789KL"),
            new Car(4, "Toyota", "RAV4", 2018, "Blue", 28000, "MN012OP")
        };
        
        // Тестирование метода getCarByBrend
        Car[] toyotaCars = getCarByBrend(cars, "Toyota");
        System.out.println("Машины марки Toyota:");
        for (Car car : toyotaCars) {
            System.out.println(car.getBrand() + " " + car.getModel() + " " + car.getYear());
        }
        
        // Тестирование метода getCarByBrendAndYearOperational
        Car[] oldToyotaCars = getCarByBrendAndYearOperational(cars, "Toyota", 5);
        System.out.println("\nМашины Toyota старше 5 лет:");
        for (Car car : oldToyotaCars) {
            System.out.println(car.getBrand() + " " + car.getModel() + " " + car.getYear() + 
                             " (лет эксплуатации: " + (getCurrentYear() - car.getYear()) + ")");
        }
    }
    
    public static Car[] getCarByBrend(Car[] cars, String brend) {
        int count = 0;
        for (Car car : cars) {
            if (car.getBrand().equalsIgnoreCase(brend)) {
                count++;
            }
        }
        
        Car[] result = new Car[count];
        int index = 0;
        for (Car car : cars) {
            if (car.getBrand().equalsIgnoreCase(brend)) {
                result[index++] = car;
            }
        }
        
        return result;
    }
    
    public static Car[] getCarByBrendAndYearOperational(Car[] cars, String brend, int years) {
        int currentYear = getCurrentYear();
        int count = 0;
        
        // Подсчет подходящих машин
        for (Car car : cars) {
            if (car.getBrand().equalsIgnoreCase(brend) && (currentYear - car.getYear()) > years) {
                count++;
            }
        }
        
        // Создание и заполнение результирующего массива
        Car[] result = new Car[count];
        int index = 0;
        for (Car car : cars) {
            if (car.getBrand().equalsIgnoreCase(brend) && (currentYear - car.getYear()) > years) {
                result[index++] = car;
            }
        }
        
        return result;
    }
    
    private static int getCurrentYear() {
        return Calendar.getInstance().get(Calendar.YEAR);
    }
}
