## Позитивный тест-кейс

### Название: Проверка успешной отправки формы с корректными данными.

**Цель:** Убедиться, что отображается алерт с текстом “Message received!”, если пользователь вводит корректные данные.

**Шаги:**
1. Открыть браузер Google Chrome
2. Перейти на страницу https://practice-automation.com/form-fields/
3. Ввести в поле Name значение "Ivan"
4. Ввести в поле Password значение "Password734"
5. В списке What is your favorite drink? выбрать Milk и Coffee
6. В списке “What is your favorite color?” выбрать Yellow
7. В поле “Do you like automation?” выбрать Yes
8. В поле Email ввести корректный email, например Ivanov@gmail.com
9. В поле Message ввести:
   •	количество инструментов из раздела Automation tools (Количество инструментов 5),
   •	инструмент с наибольшим количеством символов (Katalon Studio)
10. Нажать на кнопку Submit

**Ожидаемый результат:** Появляется алерт с текстом “Message received!”.


## Негативный тест-кейс
### Название: Проверка ошибки при пустом поле Name.

**Цель:** Убедиться, что форма не отправляется, если Name пустое.

**Шаги:**
1. Открыть браузер Google Chrome
2. Перейти на страницу https://practice-automation.com/form-fields/
3. Пропустить заполнение поля Name и оставить его пустым
4. Ввести в поле Password значение "Password734"
5. В списке What is your favorite drink? выбрать Milk и Coffee
6. В списке “What is your favorite color?” выбрать Yellow
7. В поле “Do you like automation?” выбрать Yes
8. В поле Email ввести корректный email, например Ivanov@gmail.com
9. В поле Message ввести:
   •	количество инструментов из раздела Automation tools (Количество инструментов 5),
   •	инструмент с наибольшим количеством символов (Katalon Studio)
10. Нажать на кнопку Submit

**Ожидаемый результат:** Алерт с текстом “Message received!” не появляется.