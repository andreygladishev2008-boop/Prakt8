import java.time.LocalDate
import java.time.Period
import java.time.format.DateTimeFormatter
class Student(
    val firstName: String,
    val middleName: String,
    val lastName: String,
    val gender: String,
    val group: String,
    val birthDate: LocalDate,
    var height: Double,
    var weight: Double,
    var sport: String
) {
    fun getAge(): Int {
        return Period.between(birthDate, LocalDate.now()).years
    }
    fun getBMI(): Double {
        val heightInMeters = height / 100
        return weight / (heightInMeters * heightInMeters)
    }
    fun printInfo() {
        println("\nИНФОРМАЦИЯ О СТУДЕНТЕ:")
        println("ФИО: $lastName $firstName $middleName")
        println("Пол: $gender")
        println("Группа: $group")
        println("Дата рождения: ${birthDate.format(DateTimeFormatter.ofPattern("dd.MM.yyyy"))}")
        println("Возраст: ${getAge()} лет")
        println("Рост: $height см")
        println("Вес: $weight кг")
        println("ИМТ: ${"%.1f".format(getBMI())}")
        println("Вид спорта: $sport\n")
    }
}