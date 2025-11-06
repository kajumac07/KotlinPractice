fun main() {
  // Basic variable declaration with lateinit
  exampleLateInit()
  
  // Data types examples
  dataTypesExamples()
  
  // Standard input examples
  standardInputExamples()
  
  // Collections examples
  collectionsExamples()
  
  // Operators examples
  operatorsExamples()
  
  // Conditional expressions
  conditionalExamples()
  
  // Loops examples
  loopsExamples()
  
  // Null safety examples
  nullSafetyExamples()
  
  // Functions examples
  functionsExamples()
  
  // Interface examples
  interfaceExamples()
  
  // Classes and objects examples
  classesExamples()
  
  // OOP concepts examples
  oopConceptsExamples()
}

/** LATEINIT EXAMPLE */
fun exampleLateInit() {
  println("=== LATEINIT EXAMPLE ===")
  // We can use lateinit for initialize variable later
  // Used only with var not val 
  // Useful when you can't initialize a variable immediately
  
  lateinit var name: String
  name = "Kalua"
  println("Hello World ${name}")
  println()
}

/** DATA TYPES EXAMPLES */
fun dataTypesExamples() {
  println("=== DATA TYPES EXAMPLES ===")
  
  // Numeric Data Types
  val byteValue: Byte = 127
  val shortValue: Short = 32767
  val intValue: Int = 2147483647
  val longValue: Long = 9223372036854775807L
  val floatValue: Float = 3.14f
  val doubleValue: Double = 3.141592653589793
  
  println("Numeric types: $byteValue, $shortValue, $intValue, $longValue, $floatValue, $doubleValue")
  
  // Character & String
  val charValue: Char = 'A'
  val stringValue: String = "Hello Kotlin"
  
  println("Character: $charValue, String: $stringValue")
  
  // Boolean Data Type
  val isTrue: Boolean = true
  val isFalse: Boolean = false
  
  println("Boolean: $isTrue, $isFalse")
  
  // Array Data Type
  val numbers = arrayOf(1, 2, 3, 4, 5)
  val strings = arrayOf("Apple", "Banana", "Cherry")
  
  println("Number array: ${numbers.joinToString()}")
  println("String array: ${strings.joinToString()}")
  
  // Nullable DataType
  val nullableString: String? = null
  val nonNullString: String = "This cannot be null"
  
  println("Nullable string: $nullableString")
  println("Non-null string: $nonNullString")
  println()
}

/** STANDARD INPUT EXAMPLES */
fun standardInputExamples() {
  println("=== STANDARD INPUT EXAMPLES ===")
  
  // Uncomment to test user input
  // print("Enter your name: ")
  // val userName = readln()
  // println("Your Name is ${userName}")
  
  println("Standard input functionality demonstrated (commented for automation)")
  println()
}

/** COLLECTIONS EXAMPLES */
fun collectionsExamples() {
  println("=== COLLECTIONS EXAMPLES ===")
  
  // List examples
  val fruits = mutableListOf("Apple", "Banana", "Cherry", "Apple", "Orange")
  println("Fruits list: $fruits")
  println("Second fruit: ${fruits[1]}")
  println("List size: ${fruits.size}")
  
  fruits.add("Mango")
  println("After adding Mango: $fruits")
  
  // Set examples (unique elements)
  val uniqueFruits = setOf("Apple", "Banana", "Cherry", "Apple")
  println("Unique fruits set: $uniqueFruits")
  
  // Map examples
  val map = mutableMapOf("One" to 1, "Two" to 2, "Three" to 3)
  println("Original map: $map")
  
  map.remove("One")
  println("After removing 'One': $map")
  
  map["Four"] = 4
  println("After adding 'Four': $map")
  println()
}

/** OPERATORS EXAMPLES */
fun operatorsExamples() {
  println("=== OPERATORS EXAMPLES ===")
  
  // Arithmetic operators
  val a = 10
  val b = 3
  println("Arithmetic: $a + $b = ${a + b}")
  println("Arithmetic: $a - $b = ${a - b}")
  println("Arithmetic: $a * $b = ${a * b}")
  println("Arithmetic: $a / $b = ${a / b}")
  println("Arithmetic: $a % $b = ${a % b}")
  
  // Comparison operators
  println("Comparison: $a > $b = ${a > b}")
  println("Comparison: $a == $b = ${a == b}")
  println("Comparison: $a != $b = ${a != b}")
  
  // Logical operators
  val x = true
  val y = false
  println("Logical: $x && $y = ${x && y}")
  println("Logical: $x || $y = ${x || y}")
  println("Logical: !$x = ${!x}")
  
  // Range operator
  println("Range 1..5: ${(1..5).joinToString()}")
  println("Range 1 until 5: ${(1 until 5).joinToString()}")
  println()
}

/** CONDITIONAL EXAMPLES */
fun conditionalExamples() {
  println("=== CONDITIONAL EXAMPLES ===")
  
  // if-else example
  val number = 10
  if (number > 0) {
      println("$number is positive")
  } else if (number < 0) {
      println("$number is negative")
  } else {
      println("Number is zero")
  }
  
  // when expression (similar to switch)
  val day = 3
  when (day) {
      1 -> println("Monday")
      2 -> println("Tuesday")
      3 -> println("Wednesday")
      4 -> println("Thursday")
      5 -> println("Friday")
      6 -> println("Saturday")
      7 -> println("Sunday")
      else -> println("Invalid day")
  }
  
  // when with multiple conditions
  val score = 85
  when {
      score >= 90 -> println("Grade: A")
      score >= 80 -> println("Grade: B")
      score >= 70 -> println("Grade: C")
      score >= 60 -> println("Grade: D")
      else -> println("Grade: F")
  }
  println()
}

/** LOOPS EXAMPLES */
fun loopsExamples() {
  println("=== LOOPS EXAMPLES ===")
  
  // for loop
  println("For loop 1..10:")
  for (j in 1..10) {
      print("$j ")
  }
  println()
  
  // for loop with step
  println("For loop 1..10 step 2:")
  for (j in 1..10 step 2) {
      print("$j ")
  }
  println()
  
  // for loop with collection
  val fruits = listOf("Apple", "Banana", "Cherry")
  println("Fruits loop:")
  for (fruit in fruits) {
      print("$fruit ")
  }
  println()
  
  // while loop
  println("While loop:")
  var i = 1
  while (i <= 5) {
      print("$i ")
      i++
  }
  println()
  
  // do-while loop
  println("Do-while loop:")
  var k = 1
  do {
      print("$k ")
      k++
  } while (k <= 5)
  println("\n")
}

/** NULL SAFETY EXAMPLES */
fun nullSafetyExamples() {
  println("=== NULL SAFETY EXAMPLES ===")
  
  var name: String? = null
  println("Name length with safe call: ${name?.length}")
  
  name = "Kotlin"
  println("Name length after assignment: ${name?.length}")
  
  // Elvis operator
  val length = name?.length ?: 0
  println("Length with Elvis operator: $length")
  
  // Safe cast
  val anyValue: Any = "Hello"
  val stringValue = anyValue as? String
  val intValue = anyValue as? Int
  println("Safe cast to String: $stringValue")
  println("Safe cast to Int: $intValue")
  println()
}

/** FUNCTIONS EXAMPLES */
// User defined function
fun greeting() {
  println("Hello I am User defined function")
}

// Parameterized function
fun userDetail(name: String, age: Int) {
  println("Hello my name is ${name} and my age is ${age}")
}

// Unit returning function
fun run(): Unit {
  println("I am running")
}

fun add(a: Int, b: Int): Int {
  return a + b
}

// Generic Function
fun <T> printData(data: T) {
  println("Data is $data")
}

// Lambda function
val greet: (String) -> String = { name -> "Hello, ${name}!" }

// Extension function
fun String.addExclamation(): String = "$this!"

// Infix function
infix fun Int.multiplyBy(value: Int): Int = this * value

// Member function
class Person(val name: String) {
  fun introduce() {
      println("Hi Your name is ${name}")
  }
}

fun functionsExamples() {
  println("=== FUNCTIONS EXAMPLES ===")
  
  greeting()
  userDetail("Kalua", 25)
  run()
  val sum = add(45, 50)
  println("Addition Value is ${sum}")
  printData("Hello")
  printData(1)
  println(greet("Simple"))
  
  val p = Person("Kalua")
  p.introduce()
  
  // Extension function example
  println("Extension function: ${"Kotlin".addExclamation()}")
  
  // Infix function example
  println("Infix function: ${5 multiplyBy 3}")
  println()
}

/** INTERFACE EXAMPLES */
interface Animal {
  // Default implementation
  fun makeSound() {
      println("Default function Dog bhau... bhau...")  
  } 
}

class Dog : Animal {
  // Can override or use default implementation
  override fun makeSound() {
      println("Dog Bark... Bhau.. Bhau..")
  }
}

// Multiple Interfaces
interface Engine {
  fun start() {
      println("Engine Started")
  }
}

interface Wheels {
  fun roll() {
      println("Wheels are rolling") 
  }
}

class Car : Engine, Wheels

// Handle Conflicts in Interfaces
interface A {
  fun show() {
      println("So this is Interface A")
  }
}

interface B {
  fun show() {
      println("So this is Interface B")
  }
}

class C : A, B {
  override fun show() {
      super<A>.show()   // Resolve conflict by calling A's implementation
      super<B>.show()   // Can also call B's implementation
  }
}

fun interfaceExamples() {
  println("=== INTERFACE EXAMPLES ===")
  
  val dog = Dog()
  dog.makeSound()
  
  val car = Car()
  car.start() // From Engine interface
  car.roll() // From Wheels Interface
  
  val obj = C()
  obj.show()
  println()
}

/** CLASSES AND OBJECTS EXAMPLES */
// Simple class
class SimplePerson {
  fun sayHello() {
      println("Hello from SimplePerson")
  }
}

// Primary Constructor
class Student(val name: String, val age: Int) {
  fun display() {
      println("Student name is: ${name} and his age is: ${age}")
  }
}

// Secondary Constructor
class Employee {
  var name: String
  var age: Int

  // Secondary constructor
  constructor(name: String, age: Int) {
      this.name = name
      this.age = age
  }

  fun display() {
      println("Employee name is: ${name} and age is: ${age}")
  }
}

// Init Block
class Car(val brand: String, val model: String) {
  init {
      println("Car brand is ${brand} and model is ${model}")
  }
  
  fun drive() {
      println("Driving $brand $model")
  }
}

// Data class
data class User(val name: String, val age: Int)

// Enum class
enum class Day {
  MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
}

// Sealed class
sealed class Shape {
  class Circle(val radius: Double) : Shape()
  class Rectangle(val length: Double, val width: Double) : Shape()
  class Square(val side: Double) : Shape()
}

fun printShape(shape: Shape) {
  when(shape) {
      is Shape.Circle -> println("Circle with radius ${shape.radius}")
      is Shape.Rectangle -> println("Rectangle with length ${shape.length} and width ${shape.width}")
      is Shape.Square -> println("Square with side ${shape.side}")
  }
}

// Singleton Object
object Database {
  private var connectionCount = 0
  
  fun connect() {
      connectionCount++
      println("Connected to the database. Connection count: $connectionCount")
  }
}

fun classesExamples() {
  println("=== CLASSES AND OBJECTS EXAMPLES ===")
  
  // Simple class
  val person = SimplePerson()
  person.sayHello()
  
  // Primary constructor
  val student = Student("Kalua", 25)
  student.display()
  
  // Secondary constructor
  val employee = Employee("Rahul Sharma", 24)
  employee.display()
  
  // Init block
  val car = Car("Tesla", "Model X")
  car.drive()
  
  // Data class
  val user1 = User("Vipin", 24)
  val user2 = User("Arun", 24)
  println("User1: $user1")
  println("User2: $user2")
  println("Are users equal? ${user1 == user2}")
  
  // Enum class
  val today = Day.MONDAY
  println("Today is $today")
  
  // Sealed class
  val circle = Shape.Circle(5.0)
  val rectangle = Shape.Rectangle(4.0, 6.0)
  val square = Shape.Square(3.0)
  printShape(circle)
  printShape(rectangle)
  printShape(square)
  
  // Singleton object
  Database.connect()
  Database.connect()
  println()
}

/** OOP CONCEPTS EXAMPLES */
// Abstraction
abstract class Vehicle {
  abstract fun start() // Abstract method (must be implemented by subclass)

  fun stop() { // Concrete method (directly available in subclass)
      println("Vehicle Stopped")
  }
}

class CarOOP : Vehicle() {
  override fun start() {
      println("Car Engine Started")
  }
}

// Encapsulation
class BankAccount(private var balance: Int) {
  fun deposit(amount: Int) {
      if (amount > 0) {
          balance += amount
          println("Deposited: $amount")
      }
  }
  
  fun withdraw(amount: Int): Boolean {
      if (amount > 0 && balance >= amount) {
          balance -= amount
          println("Withdrawn: $amount")
          return true
      }
      println("Insufficient balance or invalid amount")
      return false
  }

  fun getBalance(): Int {
      return balance
  }
}

// Inheritance
open class Animal {
  open fun eat() {
      println("This animal is eating")
  }
  
  open fun sleep() {
      println("This animal is sleeping")
  }
}

class DogInheritance : Animal() {
  fun bark() {
      println("Dog is barking")
  }
  
  override fun eat() {
      println("Dog is eating dog food")
  }
}

class Cat : Animal() {
  fun meow() {
      println("Cat is meowing")
  }
  
  override fun eat() {
      println("Cat is eating fish")
  }
}

// Polymorphism
// Compile-time polymorphism (Method overloading)
class Calculator {
  fun add(a: Int, b: Int): Int {
      return a + b
  }

  fun add(a: Int, b: Int, c: Int): Int {
      return a + b + c
  }

  fun add(a: Double, b: Double): Double {
      return a + b
  }
  
  fun add(vararg numbers: Int): Int {
      return numbers.sum()
  }
}

// Runtime polymorphism (Method overriding)
open class Shape {
  open fun draw() {
      println("Drawing a shape")
  }
  
  open fun area(): Double {
      return 0.0
  }
}

class Circle(private val radius: Double) : Shape() {
  override fun draw() {
      println("Drawing a circle with radius $radius")
  }
  
  override fun area(): Double {
      return Math.PI * radius * radius
  }
}

class Rectangle(private val length: Double, private val width: Double) : Shape() {
  override fun draw() {
      println("Drawing a rectangle with length $length and width $width")
  }
  
  override fun area(): Double {
      return length * width
  }
}

fun oopConceptsExamples() {
  println("=== OOP CONCEPTS EXAMPLES ===")
  
  // Abstraction
  println("--- Abstraction ---")
  val myCar = CarOOP()
  myCar.start() // Calls overridden method
  myCar.stop() // Calls inherited method
  
  // Encapsulation
  println("\n--- Encapsulation ---")
  val account = BankAccount(1000)
  account.deposit(500)
  account.withdraw(200)
  account.withdraw(2000) // Should fail
  println("Current balance: ${account.getBalance()}")
  
  // Inheritance
  println("\n--- Inheritance ---")
  val dog = DogInheritance()
  dog.eat()
  dog.sleep()
  dog.bark()
  
  val cat = Cat()
  cat.eat()
  cat.sleep()
  cat.meow()
  
  // Polymorphism
  println("\n--- Polymorphism ---")
  
  // Compile-time polymorphism
  val calc = Calculator()
  println("2 numbers: ${calc.add(5, 10)}")
  println("3 numbers: ${calc.add(5, 10, 15)}")
  println("Double numbers: ${calc.add(22.22, 25.25)}")
  println("Varargs: ${calc.add(1, 2, 3, 4, 5)}")
  
  // Runtime polymorphism
  val shapes: List<Shape> = listOf(
      Circle(5.0),
      Rectangle(4.0, 6.0),
      Shape() // Base class
  )
  
  for (shape in shapes) {
      shape.draw()
      println("Area: ${shape.area()}")
  }
}

// Run the main function
main()