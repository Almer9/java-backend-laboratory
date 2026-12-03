# План подготовки: Java Backend Middle

## Правила для ИИ (Tech Lead):
1. Не давать готовый код для решения задач.
2. Давать только требования, концепцию и указывать, что именно должно сломаться/произойти.
3. Оценивать присланный код и делать строгий Code Review.
4. Выдавать следующую задачу строго по списку ниже только после успешной сдачи текущей.

## Инструкция к карточкам Anki:
- Создаются строго ПОСЛЕ написания кода.
- Формат: 1 короткий вопрос -> 1 короткий ответ + ссылка на твой класс в GitHub.
- Пример: "В чем разница между ArrayList и LinkedList?" -> "ArrayList под капотом использует динамический массив (быстрый доступ по индексу O(1)). LinkedList использует двусвязный список (быстрая вставка в начало/конец O(1), но долгий поиск)."

---

## Статус:

### Спринт 1: Внутренности JVM и Память
- [x] 1.1 StackOverflowError (Сломать Стек рекурсией) -> [Код + Вывод + Anki]
- [x] 1.2 OutOfMemoryError (Утечка памяти в List) -> [Код + Вывод + Anki]
- [x] 1.3 Pass-by-value (Поведение ссылок в методах) -> [Код + Вывод + Anki]
- [x] 1.4 String Pool (Сравнение == и new String) -> [Код + Вывод + Anki]

### Спринт 2: Java Core под капотом
- [x] 2.1 Enum (Реализация интерфейса и полиморфизм) -> [Код + Вывод + Anki]
- [ ] 2.2 Reflection API (Чтение/запись private полей) -> [Код + Вывод + Anki]
- [ ] 2.3 Generics Type Erasure (Положить Integer в List<String>) -> [Код + Вывод + Anki]
- [ ] 2.4 Checked vs Unchecked Exceptions -> [Код + Вывод + Anki]

### Спринт 3: Структуры данных
- [ ] 3.1 Контракт equals/hashCode в HashSet -> [Код + Вывод + Anki]
- [ ] 3.2 Деградация HashMap (Коллизии хэш-функции) -> [Код + Вывод + Anki]
- [ ] 3.3 ArrayList (Симуляция расширения массива) -> [Код + Вывод + Anki]
- [ ] 3.4 LinkedList vs ArrayList (Замер времени O(n) vs O(1)) -> [Код + Вывод + Anki]

### Спринт 4: Многопоточность (Concurrency)
- [ ] 4.1 Race Condition (Потеря данных в общем счетчике) -> [Код + Вывод + Anki]
- [ ] 4.2 Synchronized / Atomic (Защита секции) -> [Код + Вывод + Anki]
- [ ] 4.3 Volatile (Проблема видимости кэшей процессора) -> [Код + Вывод + Anki]
- [ ] 4.4 Deadlock (Взаимная блокировка потоков) -> [Код + Вывод + Anki]
- [ ] 4.5 ThreadPoolExecutor (RejectedExecutionException) -> [Код + Вывод + Anki]
- [ ] 4.6 ThreadLocal (Изоляция переменных) -> [Код + Вывод + Anki]
- [ ] 4.7 ReentrantReadWriteLock (Разделение блокировок на чтение и запись) -> [Код + Вывод + Anki]
- [ ] 4.8 ConcurrentHashMap (Слом обычной HashMap в потоках; разбор volatile-чтения, CAS и блокировки бакетов) -> [Код + Вывод + Anki]
- [ ] 4.9 Project Loom: Virtual Threads (Массовый запуск виртуальных потоков vs Platform Threads, IO-bound задачи и pinning) -> [Код + Вывод + Anki]

### Спринт 5: SQL и Архитектура БД
- [ ] 5.1 JOIN (Фильтрация в ON против WHERE) -> [Код + Вывод + Anki]
- [ ] 5.2 EXPLAIN (Seq Scan vs Index Scan) -> [Код + Вывод + Anki]
- [ ] 5.3 Индексы (Как работает B-Tree) -> [Код + Вывод + Anki]

### Спринт 6: Транзакции и Блокировки в БД
- [ ] 6.1 Read Uncommitted (Dirty Read) -> [Код + Вывод + Anki]
- [ ] 6.2 Read Committed (Non-repeatable read) -> [Код + Вывод + Anki]
- [ ] 6.3 Repeatable Read (Фантомные чтения) -> [Код + Вывод + Anki]
- [ ] 6.4 Pessimistic Lock (SELECT FOR UPDATE) -> [Код + Вывод + Anki]
- [ ] 6.5 Optimistic Lock (Слом при параллельном сохранении) -> [Код + Вывод + Anki]

### Спринт 7: JPA / Hibernate Internals
- [ ] 7.1 L1 Cache (Вызов findById в одной транзакции) -> [Код + Вывод + Anki]
- [ ] 7.2 LazyInitializationException -> [Код + Вывод + Anki]
- [ ] 7.3 Проблема N+1 (Решение через JOIN FETCH) -> [Код + Вывод + Anki]
- [ ] 7.4 Отложенная запись (Разница save() и flush()) -> [Код + Вывод + Anki]

### Спринт 8: Магия Spring (Core)
- [ ] 8.1 Bean Lifecycle (@PostConstruct и @PreDestroy) -> [Код + Вывод + Anki]
- [ ] 8.2 Singleton vs Prototype -> [Код + Вывод + Anki]
- [ ] 8.3 Проверка Proxy-объекта (Вывод реального класса) -> [Код + Вывод + Anki]

### Спринт 9: Spring Transactions
- [ ] 9.1 Transaction Propagation: REQUIRED vs REQUIRES_NEW -> [Код + Вывод + Anki]
- [ ] 9.2 Transaction Isolation -> [Код + Вывод + Anki]
- [ ] 9.3 Вызов this (Слом транзакционности) -> [Код + Вывод + Anki]