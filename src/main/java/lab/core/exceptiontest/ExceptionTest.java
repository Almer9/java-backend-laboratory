package lab.core.exceptiontest;

/**
 * Эксперимент 2.4: Checked vs Unchecked Exceptions
 * Суть: Разобрать иерархию исключений и найти разницу между checked и unchecked exception.
 * Ожидание: От класса Throwable идёт два подкласса. Первый Error, второй Exception.
 * Класс Error — это класс исключений, которые unchecked, которые не проверяются на этапе компиляции. Они возникают,
 * когда программа не может продолжить работу
 * В том плане, что это или Out of Memory Error, или Stack Overflow, мы можем их отловить, но мы этого не делаем,
 * потому что после этого состояние JVM нестабильно, и их поэтому не принято отлавливать, и программа падает.
 * После этого у нас идет исключение типа exception.
 * Это checked exception, то, которое ловится на этапе компиляции.
 * Это такие exception вроде ioexception и так далее, которые компилятор предвидит и хочет, чтобы мы,
 * или написали, что метод его выбрасывает, или как-то его через try-catch отловили.
 * Также у нас идет от exception есть дочерний класс runtime exception это такие исключения которые не обязательно
 * нам обрабатывать это например nullpointer exception или arithmetic exception то есть это то что компилятор в принципе
 * может не видеть и то что нам нужно самим думать возникнет оно или нет.
 * Правило handle or declare компилятор предписывает нам соблюдать для checked exception когда он их видит.
 * Блок Finally не выполнится в тех случаях, когда код в цикле try бесконечно зациклен или был вызван System.exit()
 * Или если этот блок в потоке демоне, когда все обычные потоки завершились
 * Или случилось аварийное завершение работы JVM или выключение питания или она прям совсем сломалась.
 * Если написать в блоке Finally Return, то функция вернет этот return.
 * Если выкинуть новое исключение, то оно затрет существующее исключение.
 * Фактический результат: Совпадает с ожиданием.
 */
public class ExceptionTest {

    public static void throwChecked() throws CheckedException{
        throw new CheckedException("Checked exception thrown");
    }
    public static void throwUnchecked(){
        throw new UncheckedException("Unchecked exception thrown");
    }
    public static int testFinally(){
        try {
            throw new UncheckedException("Test unchecked exception");
        } finally {
            return 2;
        }
    }

    static void main() {

        try {
            throwChecked();
        } catch (Exception e){
            System.out.println(e.getMessage());
        }
        try {
            throwUnchecked();
        } catch (Exception e){
            System.out.println(e.getMessage());
        }
        System.out.println(testFinally());
    }
}
