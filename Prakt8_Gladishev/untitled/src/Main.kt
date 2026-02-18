import java.time.LocalDate
fun main() {
    println("ВВОД ДАННЫХ СТУДЕНТА")
    print("Введите фамилию: ")
    val lastName = readLine() ?: ""
    print("Введите имя: ")
    val firstName = readLine() ?: ""
    print("Введите отчество: ")
    val middleName = readLine() ?: ""
    print("Введите пол (мужской/женский): ")
    val gender = readLine() ?: ""
    print("Введите группу: ")
    val group = readLine() ?: ""
    println("Введите дату рождения:")
    print("Год (например, 2004): ")
    val year = readLine()?.toIntOrNull() ?: 2000
    print("Месяц (1-12): ")
    val month = readLine()?.toIntOrNull() ?: 1
    print("День: ")
    val day = readLine()?.toIntOrNull() ?: 1
    print("Введите рост (в см): ")
    val height = readLine()?.toDoubleOrNull() ?: 170.0
    print("Введите вес (в кг): ")
    val weight = readLine()?.toDoubleOrNull() ?: 70.0
    print("Введите вид спорта: ")
    val sport = readLine() ?: "не указан"
    val student = Student(
        firstName = firstName,
        middleName = middleName,
        lastName = lastName,
        gender = gender,
        group = group,
        birthDate = LocalDate.of(year, month, day),
        height = height,
        weight = weight,
        sport = sport
    )
    student.printInfo()
}