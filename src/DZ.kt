fun main(){
    //Задание 1
    val game = "Hollow Knight"
    val number = 42
    val PI = 3.1415
    val letter = 'Z'

    //Задание 2
    /*Код с ошибкой:
    val x = 10
    x = x + 10
     */
    var x = 10
    x = x + 10

    //Задание 3
    println("Задание 3")
    val pi: Double = 3.14
    val radius: Int = 5
    println(pi * radius * radius)

    //Задание 4
    println("Задание 4")
    print("Введите ваше имя: ")
    val name = readln()
    print("Введите ваш год рождения: ")
    val DOB = readln().toInt()
    println("$name, вам ${2025 - DOB} лет")

    //Задание 5
    println("Задание 5")
    print("Введите число a: ")
    val a = readln().toInt()
    print("Введите число b: ")
    val b = readln().toInt()
    println("$a + $b = ${a + b}")
    println("$a - $b = ${a - b}")
    println("$a * $b = ${a * b}")

    //Задание 6
    println("Задание 6")
    print("Введите число: ")
    val num = readln().toInt()
    val first = num / 100
    val second  = num / 10 % 10
    val third = num % 10
    println("Сумма цифр этого числа: ${first + second + third}")

    //Задание 7
    println("Задание 7")
    val delitel = readln()
    val num1 = readln()
    val num2 = readln()
    val num3 = readln()
    println("$num1$delitel$num2$delitel$num3")

    //Задание 8
    println("Задание 8")
    var number1 = readln().toInt()
    var count = 0
    while (count < 3) {
        println("${number1++}")
        count++
    }

    //Задание 9
    println("Задание 9")
    val number2 = readln().toInt()
    val first1 = number2 / 100
    val second1  = number2 / 10 % 10
    val third1 = number2 % 10
    println("$third1$second1$first1")

    //Задание 10
    println("Задание 10")
    val number3 = readln().toInt()
    println(number3 / 1000 % 10)
}