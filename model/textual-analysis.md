# Текстовый анализ

Основание — условие «Университетская информационная система» из лабораторной №10. Красным выделены кандидаты в классы, зелёным — атрибуты. Декан — роль Employee, а не самостоятельный класс.

- <span style="color:#c62828">Университет (University)</span> состоит из <span style="color:#c62828">факультетов (Faculty)</span>, разделённых на <span style="color:#c62828">кафедры (Institute)</span>. Факультет и кафедра имеют <span style="color:#218838">название (name)</span>; кафедра — <span style="color:#218838">адрес (address)</span>.
- Декан является <span style="color:#c62828">сотрудником (Employee)</span>. Известно <span style="color:#218838">количество сотрудников (employeeCount, вычисляемый)</span>. Сотрудник имеет <span style="color:#218838">социальный код (ssNo), имя (name), электронную почту (email)</span>. Различают <span style="color:#c62828">ResearchAssociate</span> и <span style="color:#c62828">AdministrativeEmployee</span>.
- Научный сотрудник прикреплён минимум к одной кафедре; известна <span style="color:#218838">область исследований (fieldOfStudy)</span>. Он может участвовать в <span style="color:#c62828">проектах (Project)</span> с <span style="color:#218838">названием, датой начала и окончания (name, start, end)</span>. <span style="color:#c62828">Participation</span> связывает сотрудника и проект, содержит <span style="color:#218838">hours</span>.
- <span style="color:#c62828">Преподаватель (Lecturer)</span> — специализация научного сотрудника. Он ведёт <span style="color:#c62828">курсы (Course)</span> с <span style="color:#218838">id, name, hours</span> (часы в неделю).

В исходном тексте не описаны роли пользователей интерфейса и конкретные сценарии ввода. Для прототипа выбрана роль сотрудника учебно-научного отдела. Из связей предметной области выведены четыре пользовательские цели: просмотреть справочник, зарегистрировать участие в проекте, прикрепить к кафедре, назначить курс. Операции поиска, проверки, сохранения — внутренние шаги, а не отдельные use case.

## Связи

Композиция University–Faculty и Faculty–Institute; агрегация Institute–ResearchAssociate; ассоциация Faculty–Employee (роль dean), Lecturer–Course; участие в проекте моделируется классом связи Participation. Обобщения: Employee ← AdministrativeEmployee, ResearchAssociate; ResearchAssociate ← Lecturer. ConsoleApp — технический класс.
