import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class BirthdayAnalyzer {
    public static void main(String[] args) {
        // 5. Создаём форматтер для вывода дат в формате dd.MM.yyyy
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

        // 1. Получить текущую дату
        LocalDate today = LocalDate.now();
        System.out.println("Текущая дата: " + today.format(formatter));

        // 2. Создать дату рождения (8 июня 2003 года)
        LocalDate birthDate = LocalDate.of(2003, 6, 8);
        System.out.println("Дата рождения: " + birthDate.format(formatter));

        // 3. Рассчитать возраст человека в годах через класс Period
        Period period = Period.between(birthDate, today);
        int age = period.getYears();
        System.out.println("Возраст: " + age + " года/лет");

        // 4. Определить, сколько дней осталось до следующего дня рождения
        // Сначала переносим день рождения на текущий год
        LocalDate nextBirthday = birthDate.withYear(today.getYear());

        // Если в этом году день рождения уже прошёл (или сегодня), то следующий будет в следующем году
        if (nextBirthday.isBefore(today) || nextBirthday.isEqual(today)) {
            nextBirthday = nextBirthday.plusYears(1);
        }

        // Считаем точное количество дней через ChronoUnit
        long daysLeft = ChronoUnit.DAYS.between(today, nextBirthday);
        
        System.out.println("Следующий день рождения: " + nextBirthday.format(formatter));
        System.out.println("До следующего дня рождения осталось дней: " + daysLeft);
    }
}