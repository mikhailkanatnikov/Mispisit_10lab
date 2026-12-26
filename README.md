# Лабораторная работа 10. UML-моделирование и реинжиниринг

**Система:** Университетская информационная система  
**Язык:** Java  
**Инструмент:** Visual Paradigm

## Описание

Университет состоит из факультетов, факультеты — из кафедр.  
Декан — руководитель факультета (роль сотрудника).  
Сотрудники: научные (`ResearchAssociate`) и административные (`AdministrativeEmployee`).  
Научный сотрудник прикреплён к кафедре, может участвовать в проектах (часы — класс `Participation`).  
Преподаватель (`Lecturer`) — научный сотрудник, ведущий курсы (`Course`).

## Диаграмма классов
<img width="1862" height="1335" alt="Class Diagram1" src="https://github.com/user-attachments/assets/40e00dab-a776-4614-8125-565400667d78" />

Классы: `University`, `Faculty`, `Institute`, `Employee`, `ResearchAssociate`, `AdministrativeEmployee`, `Lecturer`, `Project`, `Course`, `Participation`.  
Отношения: композиция (University–Faculty, Faculty–Institute), ассоциации (Institute–ResearchAssociate, ResearchAssociate–Project через `Participation`, Lecturer–Course), обобщения (Employee ← ResearchAssociate / AdministrativeEmployee, ResearchAssociate ← Lecturer).

## Код и выполнение

Исходный код: `UniversitySystem.java`.  
Скриншот запуска:
<img width="640" height="309" alt="запуск java" src="https://github.com/user-attachments/assets/ed0b0140-8dc6-45cf-bd51-51688beb4482" />

## Обратный и прямой инжиниринг

- Обратный: `Instant Reverse → Java` по `UniversitySystem.java` → диаграмма классов соответствует коду.
- Прямой: `Generate Java Code` из диаграммы → скелет в `generated_from_diagram/UniversitySystem.java`.

## Диаграмма прецедентов
<img width="880" height="474" alt="Usecase_diagram" src="https://github.com/user-attachments/assets/2dec62bb-4673-4414-bd4a-7af4eabfbe29" />

## Диаграмма последовательностей
<img width="651" height="246" alt="sequence_diagram" src="https://github.com/user-attachments/assets/7df391a1-4ca1-4140-8844-9572501d8e0e" />

Сценарий `Teach Course`: `Lecturer` → `:Lecturer` (`addCourse`), `:Lecturer` → `:Course` (`new Course`, `getHours`), возврат `4.0`.

## Диаграмма состояний
<img width="758" height="54" alt="state_diagram" src="https://github.com/user-attachments/assets/6b47877e-e90a-4799-b59f-2e75389d29e8" />




