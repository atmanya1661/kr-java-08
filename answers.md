Часть A
A1
Ответ: 3.0 3.5
Объяснение: a / b — деление двух int, результат 3, потом расширяется до double → 3.0. (double) a / b — a приводится к double, деление дробное → 3.5.

A2
Ответ: 5 11 3 6
Объяснение: Поля инициализируются x=1, y=0. Конструктор Point() вызывает this(5), в Point(int x) выполняется x=5, y=10. После возврата в Point() выполняется y += 1, итого y=11. Для new Point(3) сразу x=3, y=6.

A3
Ответ:
true
false
ClassCastException
Строка "done" не выводится.
Объяснение: a instanceof Animal → true (Cat является Animal). a instanceof Dog → false. Приведение (Dog) a компилируется (Dog и Cat — оба подклассы Animal), но в рантайме реальный объект — Cat, поэтому ClassCastException.

A4
1 ArrayIndexOutOfBoundsException — индекс 3 вне массива длиной 3.

2 NullPointerException — вызов метода у null.

3 NumberFormatException — "12a" не число.

4 ClassCastException — реальный объект String, нельзя привести к Integer.

A5
Ответ:
55
10
Объяснение: s.get() возвращает String ("5"), s.get() + i.get() — конкатенация → "55". i.get() возвращает Integer (5), i.get() + i.get() — сложение → 10. Метод get() возвращает T, компилятор подставляет конкретный тип благодаря дженерикам.

A6
Ответ:
true
false
Объяснение: equals(Point other) — перегрузка, а не переопределение Object.equals(Object). List.contains вызывает Object.equals(Object), сравнивающий ссылки, поэтому contains(b) → false.
Исправление: переопределить equals(Object o):
@Override
public boolean equals(Object o) {
if (this == o) return true;
if (!(o instanceof Point)) return false;
Point other = (Point) o;
return x == other.x && y == other.y;
}

A7
Ответ: [fig, kiwi, pear, banana]
Объяснение: comparing(String::length) сортирует по длине. thenComparing(Comparator.naturalOrder()) для слов одинаковой длины применяет алфавитный порядок. fig(3), kiwi(4), pear(4), banana(6); kiwi раньше pear по алфавиту.

A8
Ответ:
[kiwi, pear, plum]
2 0 null 4
Объяснение: groupingBy(String::length) группирует по длине. Ключи — Integer (длина), значения — List<String>. byLen.get(4) → [kiwi, pear, plum]; byLen.get(3).size() = 2 (fig, nut); byLen.get(9) = null; byLen.size() = 4.

Часть B
Ошибка 1 — == для строк в find
Место: if (s.getName() == name).
Причина: сравниваются ссылки, а не содержимое. Для строк из консоли/файла всегда false.
Исправление:
if (s.getName().equals(name)) {

Ошибка 2 — целочисленное деление в average
Место: return sum / students.size();.
Причина: sum и size() — int, деление целочисленное, 4.5 превращается в 4.
Исправление:
return (double) sum / students.size();

Ошибка 3 — возврат внутреннего списка в getStudents
Место: return students;.
Причина: возвращается ссылка на внутренний список, внешний код может его изменить.
Исправление:
List<Student> getStudents() {
return List.copyOf(students);
}