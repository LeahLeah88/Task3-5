class Employee(
    val surname: String,
    val name: String,
    val patronymic: String,
    val position: String,
    val email: String,
    val phone: String,
    val salary: Int,
    val age: Int
) {
    // Вторичный конструктор для сотрудников
    // на испытательном сроке
    constructor(
        surname: String,
        name: String,
        patronymic: String,
        position: String,
        email: String,
        phone: String,
        age: Int
    ) : this(
        surname, name, patronymic,
        position, email, phone, 0, age
    )

    // Метод вывода информации о сотруднике
    fun printInfo() {
        println("ФИО: $surname $name $patronymic")
        println("Должность: $position")
        println("Email: $email")
        println("Телефон: $phone")

        if (salary == 0) {
            println("Зарплата: не назначена (испытательный срок)")
        } else {
            println("Зарплата: $salary руб.")
        }

        println("Возраст: $age лет")
        println("--------------------------------")
    }
}

fun main() {
    // Создание массива из пяти сотрудников
    val employees = arrayOf(
        Employee(
            "Петров", "Алексей", "Иванович",
            "Менеджер", "petrov@example.ru",
            "+7 (999) 123-45-67", 60000, 35
        ),
        Employee(
            "Иванов", "Сергей", "Петрович",
            "Директор", "ivanov@example.ru",
            "+7 (999) 234-56-78", 120000, 45
        ),
        Employee(
            "Сидорова", "Анна", "Олеговна",
            "Бухгалтер", "sidorova@example.ru",
            "+7 (999) 345-67-89", 80000, 42
        ),
        Employee(
            "Смирнов", "Дмитрий", "Андреевич",
            "Программист", "smirnov@example.ru",
            "+7 (999) 456-78-90", 100000, 28
        ),
        Employee(
            "Козлов", "Андрей", "Викторович",
            "Администратор", "kozlov@example.ru",
            "+7 (999) 567-89-01", 47
        )
    )

    // Вывод сотрудников старше 40 лет
    employees.forEach { employee ->
        if (employee.age > 40) {
            employee.printInfo()
        }
    }
}
