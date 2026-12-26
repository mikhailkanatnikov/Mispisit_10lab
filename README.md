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
<img width="1862" height="1335" alt="Class Diagram1" src="https://github.com/user-attachments/assets/29a726bd-1c00-4682-9e86-ac1a60dd8692" />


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
<img width="880" height="474" alt="Usecase_diagram" src="https://github.com/user-attachments/assets/2efa4c6c-4a97-4419-9d2f-cdc4d362298f" />


## Диаграмма последовательностей
<img width="651" height="246" alt="sequence_diagram" src="https://github.com/user-attachments/assets/98b90ad9-966f-44d1-aa8d-3b2ccf581740" />


Сценарий `Teach Course`: `Lecturer` → `:Lecturer` (`addCourse`), `:Lecturer` → `:Course` (`new Course`, `getHours`), возврат `4.0`.

## Диаграмма состояний
<img width="758" height="54" alt="state_diagram" src="https://github.com/user-attachments/assets/c6923551-48a6-4f9d-b090-84e16779ada1" />





