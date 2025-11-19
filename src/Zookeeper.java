import java.util.List;

// Класс Смотритель
class Zookeeper extends AbstractStaff {
    private String assignedArea;
    private int animalsUnderCare;

    public Zookeeper(String name, int employeeId, double salary, String hireDate,
                     String assignedArea, int animalsUnderCare) {
        super(name, employeeId, salary, hireDate);
        this.assignedArea = assignedArea;
        this.animalsUnderCare = animalsUnderCare;
    }

    // Инкапсуляция
    public String getAssignedArea() {
        return assignedArea;
    }

    public void setAssignedArea(String assignedArea) {
        this.assignedArea = assignedArea;
    }

    public int getAnimalsUnderCare() {
        return animalsUnderCare;
    }

    public void setAnimalsUnderCare(int animalsUnderCare) {
        if (animalsUnderCare < 0) {
            throw new IllegalArgumentException("Количество животных не может быть отрицательным");
        }
        this.animalsUnderCare = animalsUnderCare;
    }

    @Override
    public void work() {
        System.out.println(getName() + " заботится о животных в зоне: " + assignedArea);
    }

    @Override
    public void cleanEnclosure(Enclosure enclosure) {
        System.out.println(getName() + " тщательно чистит вольер: " + enclosure.getEnclosureType());
        enclosure.displayAnimals();
    }

    // Полиморфизм: кормит всех животных в вольере через интерфейс Animal
    public void feedAnimalsInEnclosure(Enclosure enclosure) {
        System.out.println("\n🍽️ " + getName() + " кормит животных в вольере: " +
                enclosure.getEnclosureType());

        List<Animal> animals = enclosure.getAnimals();
        if (animals.isEmpty()) {
            System.out.println("Вольер пуст, некого кормить");
            return;
        }

        // Демонстрация полиморфизма - один метод для всех типов животных
        for (Animal animal : animals) {
            System.out.print("Кормление " + animal.getClass().getSimpleName() + ": ");
            animal.feed(); // Полиморфный вызов
        }

        System.out.println("Все животные накормлены! ✅");
    }

    public void checkAnimalsHealth(Enclosure enclosure) {
        System.out.println(getName() + " проверяет здоровье животных в " +
                enclosure.getEnclosureType());
        for (Animal animal : enclosure.getAnimals()) {
            System.out.println("- " + animal.getClass().getSimpleName() + " в порядке");
        }
    }
}