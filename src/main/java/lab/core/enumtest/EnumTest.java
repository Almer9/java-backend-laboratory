package lab.core.enumtest;

/**
 * Эксперимент 2.1: Реализация интерфейса и полиморфизм ENUM.
 *
 * Суть: Демонстрация имплементации интерфейса ENUMом.
 * Ожидание: Для каждого созданного экземпляра переопределяем метод, который содержит кастомную логику.
 * Фактический результат: Совпадает с ожиданием.
 * Вывод: Когда мы делаем переопределение методов через override, то компилятор делает сам клас enum абстрактным и для каждой сущности делает подкласс
 */
public class EnumTest {
    static void main() {
        for(CustomerStatus status: CustomerStatus.values()){
            System.out.println(status.name().concat(" ").concat(String.valueOf(status.calculateDiscount(1000.0))));
        }
    }
}
