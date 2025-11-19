// Класс Ветеринар
class Veterinarian extends AbstractStaff {
    private String licenseNumber;
    private String specialization;
    private int yearsOfExperience;

    public Veterinarian(String name, int employeeId, double salary, String hireDate,
                        String licenseNumber, String specialization, int yearsOfExperience) {
        super(name, employeeId, salary, hireDate);
        this.licenseNumber = licenseNumber;
        this.specialization = specialization;
        this.yearsOfExperience = yearsOfExperience;
    }

    // Инкапсуляция: приватные поля с геттерами/сеттерами
    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        if (licenseNumber == null || licenseNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Номер лицензии не может быть пустым");
        }
        this.licenseNumber = licenseNumber;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(int yearsOfExperience) {
        if (yearsOfExperience < 0) {
            throw new IllegalArgumentException("Опыт работы не может быть отрицательным");
        }
        this.yearsOfExperience = yearsOfExperience;
    }

    @Override
    public void work() {
        System.out.println(getName() + " проводит осмотр животных");
    }

    @Override
    public void cleanEnclosure(Enclosure enclosure) {
        System.out.println(getName() + " проверяет чистоту вольера: " + enclosure.getEnclosureType());
    }

    // Полиморфизм: метод работает с любым Animal
    public void examineAnimal(Animal animal) {
        System.out.println("\n🔍 " + getName() + " осматривает " +
                animal.getClass().getSimpleName() + ":");

        // Демонстрация полиморфизма - работаем с интерфейсом Animal
        System.out.print("Проверка звука: ");
        animal.makeSound();

        System.out.print("Проверка аппетита: ");
        animal.feed();

        // Дополнительная проверка для позвоночных
        if (animal instanceof Vertebrate) {
            Vertebrate vertebrate = (Vertebrate) animal;
            System.out.println("Вес: " + vertebrate.getWeight() + " кг");
            System.out.println("Возраст: " + vertebrate.getAge() + " лет");
            vertebrate.move();
            vertebrate.sleep();
        }

        System.out.println("Осмотр завершен ✅");
    }

    public void giveVaccination(Animal animal) {
        System.out.println(getName() + " делает прививку " +
                animal.getClass().getSimpleName());
    }
}