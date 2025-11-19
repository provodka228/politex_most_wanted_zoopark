import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== СИСТЕМА УПРАВЛЕНИЯ ЗООПАРКОМ ===\n");

        // Создание животных
        Lion lion = new Lion("Симба", 5, 190.5, "золотистая");
        Elephant elephant = new Elephant("Дамбо", 10, 4500.0, 1.2);
        Snake snake = new Snake("Каа", 3, 15.5, 25.0, 3.8);

        // Создание вольеров
        Enclosure savannaEnclosure = new Enclosure("Саванна", 500.0);
        Enclosure reptileEnclosure = new Enclosure("Террариум", 50.0);

        // Добавление животных в вольеры
        savannaEnclosure.addAnimal(lion);
        savannaEnclosure.addAnimal(elephant);
        reptileEnclosure.addAnimal(snake);

        // СОЗДАНИЕ ПЕРСОНАЛА (НОВЫЙ КОД)
        Veterinarian vet = new Veterinarian("Доктор Иванов", 101, 75000, "2020-05-15",
                "VET-12345", "Хирургия", 8);

        Zookeeper keeper = new Zookeeper("Мария Петрова", 102, 45000, "2021-03-20",
                "Саванна и Террариум", 3);

        // Демонстрация вольеров
        savannaEnclosure.displayAnimals();
        reptileEnclosure.displayAnimals();

        // Демонстрация полиморфизма
        System.out.println("\n4. ДЕМОНСТРАЦИЯ ПОЛИМОРФИЗМА:");

        // Создаем список разных животных
        List<Animal> allAnimals = new ArrayList<>();
        allAnimals.add(lion);
        allAnimals.add(elephant);
        allAnimals.add(snake);

        System.out.println("Один и тот же код (animal.makeSound()) для разных животных:");
        for (Animal animal : allAnimals) {
            animal.makeSound(); // Полиморфное поведение
        }

        savannaEnclosure.makeAllAnimalsSound();
        reptileEnclosure.makeAllAnimalsSound();

        System.out.println("\n5. КОРМЛЕНИЕ ЖИВОТНЫХ:");
        savannaEnclosure.feedAllAnimals();
        reptileEnclosure.feedAllAnimals();

        System.out.println("\n6. СПЕЦИФИЧЕСКИЕ МЕТОДЫ ЖИВОТНЫХ:");
        lion.hunt();
        elephant.sprayWater();
        snake.baskInSun();
        snake.shedSkin();

        // ДЕМОНСТРАЦИЯ РАБОТЫ ПЕРСОНАЛА (НОВЫЙ КОД)
        System.out.println("\n" + "=".repeat(50));
        System.out.println("7. РАБОТА ПЕРСОНАЛА ЗООПАРКА");
        System.out.println("=".repeat(50));

        // Информация о персонале
        System.out.println("\n📋 ИНФОРМАЦИЯ О ПЕРСОНАЛЕ:");
        System.out.println("Ветеринар: " + vet);
        System.out.println("Смотритель: " + keeper);

        // Рабочий день смотрителя
        System.out.println("\n👩‍💼 РАБОЧИЙ ДЕНЬ СМОТРИТЕЛЯ:");
        keeper.work();
        keeper.feedAnimalsInEnclosure(savannaEnclosure); // Полиморфизм!
        keeper.feedAnimalsInEnclosure(reptileEnclosure); // Полиморфизм!
        keeper.cleanEnclosure(savannaEnclosure);
        keeper.checkAnimalsHealth(savannaEnclosure);

        // Рабочий день ветеринара
        System.out.println("\n👨‍⚕️ РАБОЧИЙ ДЕНЬ ВЕТЕРИНАРА:");
        vet.work();
        vet.examineAnimal(lion);      // Полиморфизм!
        vet.examineAnimal(elephant);  // Полиморфизм!
        vet.examineAnimal(snake);     // Полиморфизм!
        vet.giveVaccination(lion);
        vet.cleanEnclosure(reptileEnclosure);

        // Демонстрация полиморфизма с персоналом
        System.out.println("\n🔄 ПОЛИМОРФИЗМ С ПЕРСОНАЛОМ:");

        // Создаем список сотрудников (полиморфизм)
        List<Staff> staffMembers = new ArrayList<>();
        staffMembers.add(vet);
        staffMembers.add(keeper);

        System.out.println("\nВсе сотрудники выполняют свою работу:");
        for (Staff staff : staffMembers) {
            System.out.print("• " + staff.getName() + ": ");
            staff.work(); // Полиморфный вызов
        }

        System.out.println("\nВсе сотрудники убирают вольеры:");
        for (Staff staff : staffMembers) {
            staff.cleanEnclosure(savannaEnclosure); // Полиморфный вызов
        }

        // Демонстрация инкапсуляции
        System.out.println("\n🔒 ПРОВЕРКА ИНКАПСУЛЯЦИИ:");

        // Попытка установить некорректные данные
        try {
            keeper.setSalary(-1000);
        } catch (IllegalArgumentException e) {
            System.out.println("✅ Защита данных: " + e.getMessage());
        }

        try {
            vet.setLicenseNumber("");
        } catch (IllegalArgumentException e) {
            System.out.println("✅ Защита данных: " + e.getMessage());
        }

        // Корректное изменение данных
        vet.setYearsOfExperience(9);
        keeper.setAnimalsUnderCare(4);
        System.out.println("✅ Обновленные данные: " + vet.getName() +
                " теперь имеет " + vet.getYearsOfExperience() + " лет опыта");

        System.out.println("\n=== ДЕМОНСТРАЦИЯ ЗАВЕРШЕНА ===");
    }
}