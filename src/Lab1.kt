fun main() {
    //Задание 1
    val name = "Denis" //Объявить переменную с именем 'name' и присвоить ей значение "Denis"
    val age = 18 //Объявить переменну с именем 'age' и присвоить ей значение "18"
    println("Hello") //Вывод на консоль "Hello"
    println("My name is $name") //Вывод на консоль "My name is [name]" с использованием значения переменной 'name'
    println("My age is $age") //Вывод на консоль "My age is [age]" с использованием значения переменной 'age'
    val a = 10 //Объявить переменную с именем 'a' и присвоить ей значение "10"
    val b = 15 //Объявить переменную с именем 'b' и присвоить ей значение "15"
    val c = a + b + 8 //Объявить переменную с именем 'c' и присвоить ей значение суммы переменных a, b и 8
    val str = c.toString() //Объявить переменную с именем 'str' и присвоить ей значение переменной c, преобразовав его в строковый тип данных
    println(str) //Вывод значения переменной 'str' на консоль
    val numList = arrayOf(1, 2, 3) //Объявить переменную с именем 'numList' и присвоить ей значение массива, состоящего из значений 1, 2, 3
    var x = 0 //Объявить переменную с именем 'x' и присвоить ей значение "0"
    while (x < 3) { //цикл выполняется пока x меньше 3
        println("Item $x is ${numList[x]}") //Вывод на консоль "Item [индекс элемента] is [элемент массива по индексу x]"
        x = x + 1 //увелечение индекса
    }

    //Задание 2
    val a1: Int = 7
    val b1: Double = 3.5
    val b2 = b1.toInt()
    val sum = a1 + b2
    val diff = a1 / b2
    println("sum = $sum")
    println("diff = $diff")

    //Задание 3
    var x1: Float = 65.2F
    var isPunk: String = "true"
    var message: String = "Hello"
    isPunk = isPunk + "10"
    var y: String = "15"
    y = y + "hello"

    //Задание 4
    print("Введите ваше имя: ")
    val name1 = readln()
    print("Введите ваш возраст: ")
    val age1 = readln()
    val ag1 = age1.toInt()
    println("Через 5 лет вам будет ${ag1 + 5} лет")

    //Задание 5
    val unreadCount =5
    val readcount =100
    println("У вас ${unreadCount + readcount} сообщений")

    //Задание 6
    val a2 = 10
    val b3 = 3
    println("Сумма: ${a2 + b3}")
    println("Разность: ${a2 - b3}")
    println("Произведение: ${a2 * b3}")
    println("Частное: ${a2 / b3}")
    println("Остаток: ${a2 % b3}")

    //Задание 7
    println("Введите a: ")
    val a3 = readln().toInt()
    println("Введите b: ")
    val b4 = readln().toInt()
    println("Сумма: ${a3 + b4}")
    println("Разность: ${a3 - b4}")
    println("Произведение: ${a3 * b4}")
    println("Частное: ${a3 / b4}")
    println("Остаток: ${a3 % b4}")

    //Задание 8
    val a4 = 5
    val b5 = 2
    println(a4 / b5)
    println(a4 % b5)

    //Задание 9
    val totalSeconds = readln().toInt()
    val hours = totalSeconds / 3600
    val minutes = totalSeconds % 3600 / 60
    val seconds = totalSeconds % 3600 % 60
    println("$hours ч $minutes мин $seconds сек")

    //Задание 10
    val fahrenheit = readln().toDouble()
    val celsius = (fahrenheit - 32) * (5 / 9)
    println("$fahrenheit F = $celsius C")
}