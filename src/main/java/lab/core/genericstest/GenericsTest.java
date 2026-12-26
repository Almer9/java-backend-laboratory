package lab.core.genericstest;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
/**
 * Эксперимент 2.3: Generics Type Erasure (Положить Integer в List<String>)
 * Суть: Разобрать стирание типов и проверить его на практике.
 * Ожидание: В список с любым generic типом при помощи рефлексии или создания списка с сырым типом и
 * присвоением ему ссылки на наш generic список можно положить любой объект.
 * При этом при дальнейшем прочтении этого списка и этого элемента из оригинального списка с дженериком
 * выдаст при неправильном типе classCastException, потому что JVM пытается привести это значение к типу,
 * которое действительно там должно лежать, а оно там не лежит по тем или иным причинам.
 * Фактический результат: Совпадает с ожиданием.
 * Вывод: При помощи рефлексии или списка с сырым типом можно в одну коллекцию вложить элементы разного типа.
 * При этом при стандартной попытке обратиться к элементам такой коллекции выдаст ошибку, можно это обойти путем
 * доставания элементов из сырой коллекции и явно приводить типы вручную. System.out.println(list) не упал потому что
 * внутри AbstractCollection.toString() элементы перебираются как Object, и для каждого вызывается String.valueOf(obj)
 * (toString()), поэтому checkcast к String там не происходит.
 */
public class GenericsTest {

    static void main() throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        List<String> list = new ArrayList<>();
        list.add("Hello");
        Method addMethod = List.class.getMethod("add", Object.class);
        addMethod.invoke(list, 123);
        System.out.println(list);
        try {
            for (String s : list) {
                System.out.println(s);
            }
        } catch (ClassCastException e){
            System.out.println("Wrong type on: " + e.getMessage());
        }
    }
}