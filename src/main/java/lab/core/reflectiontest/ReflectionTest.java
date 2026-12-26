package lab.core.reflectiontest;

import java.lang.reflect.Field;
/**
 * Эксперимент 2.2: Reflection API (Чтение/запись private полей).
 * Суть: Разбор изменения и чтения полей через Reflection API.
 * Ожидание: Для поля, в котором setAccessible(true), если оно не final то изменится, иначе тоже изменится, но не выведет через геттер т.к компилятор увидел
 * что у нас значение задалось в той же строке, не в конструкторе, поэтому он прямо в байт код зашил это и конструктор теперь всегда его выдает
 * , если флаг не стоит, без setAccessible будет IllegalAccessException
 * Фактический результат: Совпадает с ожиданием.
 * Вывод: Если поле final или нет флага setAccessible то оно при первом не изменит, во втором выдаст ошибку
 */
public class ReflectionTest {

    static void main() throws NoSuchFieldException, IllegalAccessException {
        SecretBox secretBox = new SecretBox();
        Field field = SecretBox.class.getDeclaredField("secret");
        try {
            field.set(secretBox, "newsecret");
        } catch (IllegalAccessException e){
            System.out.println("IllegalAccessException");
        }

        field.setAccessible(true);
        System.out.println(field.get(secretBox));
        field.set(secretBox, "hacked");
        System.out.println(field.get(secretBox));
        System.out.println(secretBox.getCode());
        Field intField = SecretBox.class.getDeclaredField("code");
        intField.setAccessible(true);
        intField.set(secretBox, 98);
        System.out.println(intField.get(secretBox));
        System.out.println(secretBox.getCode());
    }
}
