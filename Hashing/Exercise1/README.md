## Exercise 1 – Employees and Projects Using CBHT

In this task, you will work with two objects: **Employees** and **Projects**.

An employee is defined by two values:
- Name (`String`)
- Age (integer)

A project is defined by two values:
- Working Hours (integer)
- Hourly Rate (integer)

The total salary for a project is calculated as the product of the working hours and the hourly rate.

Employees will receive project offers and must choose the project that provides them with the highest total salary. If they receive multiple offers with the same highest salary, they must choose the first one.

Your task is to help the employees by using a **CBHT with 10 buckets**, where each employee's best offer will be stored.

For the hash function, use the product of the employee's age and the ASCII value of the first letter of their name.

### Input

The first line contains an integer `N`, representing the number of project offers.

The following `N` lines contain four values each, describing an offer:
- Employee's name
- Employee's age
- Project's working hours
- Project's hourly rate

### Output

Print the entire hash table using the provided `toString` method.

Each employee must be printed in the format:

`<name, age>`

where `name` and `age` represent the employee's name and age, respectively. Implement this format in the `toString` method.

Each project must be printed in the format:

`<time, rate>`

where `time` and `rate` represent the project's working hours and hourly rate, respectively. Implement this format in the `toString` method.

### Example

**Input:**
```text
5
Martin 25 3 100
Jana 26 4 90
Martin 25 5 120
Jana 26 2 95
Nenad 20 6 80
```

**Output:**
```text
0:<<Nenad, 20>,<6, 80>>
1:
2:
3:
4:<<Jana, 26>,<4, 90>>
5:<<Martin, 25>,<5, 120>>
6:
7:
8:
9:
```

---

## Задача 1 – Вработени и проекти со користење на CBHT

Во оваа задача ќе работите со два објекти: **Вработени** и **Проекти**.

Еден вработен е дефиниран со две вредности:
- Име (`String`)
- Возраст (цел број)

Еден проект е дефиниран со две вредности:
- Работно време (цел број)
- Плата по час (цел број)

Вкупната плата за еден проект се пресметува како производ од работното време и платата по час.

Вработените ќе добиваат понуди за проекти и треба да го изберат проектот од кој ќе добијат најголема вкупна плата. Доколку имаат повеќе понуди со иста најголема плата, треба да ја изберат првата таква понуда.

Вашата задача е да им помогнете на вработените со користење на **CBHT со 10 кофички**, во која за секој вработен ќе ја чувате неговата најдобра понуда.

За хеш-функција користете го производот од возраста на вработениот и ASCII-вредноста на првата буква од неговото име.

### Влез

Во првиот ред е даден цел број `N`, кој го означува бројот на понуди.

Во следните `N` редови се дадени по четири вредности за секоја понуда:
- Име на вработениот
- Возраст на вработениот
- Работно време на проектот
- Плата по час на проектот

### Излез

Отпечатете ја целата хеш-табела (со готовиот `toString` метод).

Секој вработен треба да се печати во формат:

`<name, age>`

каде што `name` и `age` треба да бидат името и возраста на вработениот соодветно. Овој формат имплементирајте го во `toString` методот.

Секој проект треба да се печати во формат:

`<time, rate>`

каде што `time` и `rate` треба да бидат работното време и платата по час на проектот соодветно. Овој формат имплементирајте го во `toString` методот.

### Пример

**Влез:**
```text
5
Martin 25 3 100
Jana 26 4 90
Martin 25 5 120
Jana 26 2 95
Nenad 20 6 80
```

**Излез:**
```text
0:<<Nenad, 20>,<6, 80>>
1:
2:
3:
4:<<Jana, 26>,<4, 90>>
5:<<Martin, 25>,<5, 120>>
6:
7:
8:
9:
```




## Test Cases


### Test Case 1

**Input:**
```text
5
Martin 25 3 100
Jana 26 4 90
Martin 25 5 120
Jana 26 2 95
Nenad 20 6 80
```
**Expected output:**

```text
0:<<Nenad, 20>,<6, 80>>
1:
2:
3:
4:<<Jana, 26>,<4, 90>>
5:<<Martin, 25>,<5, 120>>
6:
7:
8:
9:
```




### Test Case 2

**Input:**
```text
4
Slave 40 1 50
Milan 35 3 200
Slave 40 2 100
Milan 35 1 150
```
**Expected output:**

```text
0:<<Slave, 40>,<2, 100>>
1:
2:
3:
4:
5:<<Milan, 35>,<3, 200>>
6:
7:
8:
9:
```




### Test Case 3

**Input:**
```text
3
Ana 22 4 300
Vlade 20 2 200
Ana 22 3 400
```
**Expected output:**

```text
0:<<Vlade, 20>,<2, 200>> <<Ana, 22>,<4, 300>>
1:
2:
3:
4:
5:
6:
7:
8:
9:
```





### Test Case 4

**Input:**
```text
6
Marko 28 2 100
Marko 28 3 150
Petar 32 1 200
Petar 32 2 180
Jasna 25 5 250
Jasna 25 1 100
```
**Expected output:**

```text
0:<<Jasna, 25>,<5, 250>> <<Petar, 32>,<2, 180>>
1:
2:
3:
4:
5:
6:<<Marko, 28>,<3, 150>>
7:
8:
9:
```





### Test Case 5

**Input:**
```text
1
Mitko 45 10 500
```
**Expected output:**

```text
0:
1:
2:
3:
4:
5:<<Mitko, 45>,<10, 500>>
6:
7:
8:
9:
```





### Test Case 6

**Input:**
```text
4
Toni 45 10 500
Toni 42 30 600
Ana 20 10 300
Jana 20 15 350
```
**Expected output:**

```text
0:<<Jana, 20>,<15, 350>> <<Ana, 20>,<10, 300>> <<Toni, 45>,<10, 500>>
1:
2:
3:
4:
5:
6:
7:
8:<<Toni, 42>,<30, 600>>
9:
```




### Test Case 7

**Input:**
```text
20
Nenad 23 5 220
Jana 27 7 300
Ana 19 6 210
Slave 31 4 280
Martin 29 3 250
Mitko 37 2 300
Milan 33 9 400
Jasna 25 5 320
Nenad 23 4 200
Martin 29 7 280
Jana 27 2 250
Mitko 37 5 350
Slave 31 8 400
Jasna 25 6 330
Ana 19 9 300
Milan 33 4 350
Vlade 41 3 360
Martin 29 6 270
Jasna 25 9 500
Vlade 41 8 600
```
**Expected output:**

```text
0:<<Jasna, 25>,<9, 500>>
1:<<Milan, 33>,<9, 400>>
2:
3:<<Martin, 29>,<7, 280>> <<Slave, 31>,<8, 400>>
4:<<Nenad, 23>,<5, 220>>
5:<<Ana, 19>,<9, 300>>
6:<<Vlade, 41>,<8, 600>>
7:
8:<<Jana, 27>,<7, 300>>
9:<<Mitko, 37>,<5, 350>>
```





### Test Case 8

**Input:**
```text
20
Martin 27 5 250
Luka 33 7 400
Jana 19 6 200
Nenad 29 4 220
Ana 21 8 330
Slave 25 3 280
Milan 37 9 420
Jasna 31 5 340
Marko 29 2 190
Mitko 35 6 360
Vlade 41 4 310
Nenad 29 7 260
Ana 21 9 350
Jana 19 4 230
Luka 33 8 450
Slave 25 6 300
Martin 27 9 400
Jasna 31 7 360
Milan 37 5 390
Vlade 41 9 500
```
**Expected output:**

```text
0:
1:
2:<<Nenad, 29>,<7, 260>>
3:<<Marko, 29>,<2, 190>>
4:<<Jasna, 31>,<7, 360>>
5:<<Mitko, 35>,<6, 360>> <<Slave, 25>,<6, 300>> <<Ana, 21>,<9, 350>>
6:<<Vlade, 41>,<9, 500>> <<Jana, 19>,<6, 200>>
7:
8:<<Luka, 33>,<8, 450>>
9:<<Milan, 37>,<9, 420>> <<Martin, 27>,<9, 400>>
```





### Test Case 9

**Input:**
```text
20
Martin 23 5 250
Luka 33 7 400
Jana 19 6 200
Nenad 29 4 220
Ana 21 8 330
Slave 26 3 280
Milan 37 9 420
Jasna 31 5 340
Marko 29 2 190
Mitko 35 6 360
Vlade 41 4 310
Nenad 29 7 260
Ana 21 9 350
Jana 19 4 230
Luka 33 8 450
Slave 25 6 300
Martin 27 9 400
Jasna 31 7 360
Milan 37 5 390
Vlade 41 9 500
```
**Expected output:**

```text
0:
1:<<Martin, 23>,<5, 250>>
2:<<Nenad, 29>,<7, 260>>
3:<<Marko, 29>,<2, 190>>
4:<<Jasna, 31>,<7, 360>>
5:<<Slave, 25>,<6, 300>> <<Mitko, 35>,<6, 360>> <<Ana, 21>,<9, 350>>
6:<<Vlade, 41>,<9, 500>> <<Jana, 19>,<6, 200>>
7:
8:<<Slave, 26>,<3, 280>> <<Luka, 33>,<8, 450>>
9:<<Martin, 27>,<9, 400>> <<Milan, 37>,<9, 420>>
```




### Test Case 10

**Input:**
```text
20
Martin 25 4 250
Martin 27 5 270
Jana 19 6 300
Jana 21 7 330
Nenad 33 9 400
Nenad 35 8 370
Slave 27 4 310
Slave 29 6 340
Milan 31 7 450
Milan 33 9 490
Marko 23 2 200
Marko 25 3 220
Jasna 29 8 410
Jasna 31 9 420
Ana 21 6 300
Ana 23 8 350
Mitko 35 5 360
Mitko 37 7 400
Vlade 29 6 370
Vlade 31 8 450
```
**Expected output:**

```text
0:<<Nenad, 35>,<8, 370>>
1:<<Marko, 23>,<2, 200>> <<Milan, 33>,<9, 490>> <<Slave, 27>,<4, 310>>
2:
3:
4:<<Vlade, 29>,<6, 370>> <<Jasna, 31>,<9, 420>> <<Nenad, 33>,<9, 400>> <<Jana, 21>,<7, 330>>
5:<<Mitko, 35>,<5, 360>> <<Ana, 23>,<8, 350>> <<Ana, 21>,<6, 300>> <<Marko, 25>,<3, 220>> <<Martin, 25>,<4, 250>>
6:<<Vlade, 31>,<8, 450>> <<Jasna, 29>,<8, 410>> <<Jana, 19>,<6, 300>>
7:<<Milan, 31>,<7, 450>> <<Slave, 29>,<6, 340>>
8:
9:<<Mitko, 37>,<7, 400>> <<Martin, 27>,<5, 270>>
```
