import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

public class WriteFile {
    public void main(String[] args){
        String filePath = "C:\\Users\\selcan.kerimli\\Desktop\\test.txt";
        String textContent= """
                Java Master Study Guide: Topic-by-Topic
                
                This guide provides a dedicated section for every topic in your curriculum, including definitions and syntax examples.
                
                1. Introduction to Java
                
                Java is a class-based, object-oriented programming language designed to have as few implementation dependencies as possible. It runs on the JVM (Java Virtual Machine), making it platform-independent.
                
                2. Variables
                
                Containers for storing data.
                
                Types: int (integers), double (decimals), char (single characters), boolean (true/false), and String (text).
                
                Declaration: int age = 25;
                
                3. User Input
                
                Handled by the Scanner class.
                
                Scanner scanner = new Scanner(System.in);
                String input = scanner.nextLine();
                
                
                4. Arithmetic
                
                Basic math operations: + (Addition), - (Subtraction), * (Multiplication), / (Division), % (Modulus/Remainder).
                
                5. If Statements
                
                Conditional branching.
                
                if (condition) { // code }\s
                else if (condition) { // code }\s
                else { // code }
                
                
                6. Random Numbers
                
                Using the Random class for generating pseudo-random values.
                
                Random random = new Random();
                int num = random.nextInt(10); // 0 to 9
                
                
                7. Math Class
                
                A built-in utility class for math functions: Math.pow(2, 3), Math.sqrt(16), Math.max(10, 20), Math.PI.
                
                8. Printf
                
                Formatted printing using specifiers: %d (integer), %f (float), %s (string), %c (char).
                System.out.printf("Hello %s, age %d", name, age);
                
                9. Nested If Statements
                
                An if statement placed inside the body of another if statement to check multiple levels of conditions.
                
                10. String Methods
                
                Built-in functions for text: .length(), .toUpperCase(), .toLowerCase(), .trim(), .equals(), .equalsIgnoreCase().
                
                11. Substrings
                
                Extracting a portion of a string.
                String sub = "Hello".substring(0, 2); // "He"
                
                12. Ternary Operator
                
                A shorthand for if-else.
                String result = (age >= 18) ? "Adult" : "Minor";
                
                13. Enhanced Switches
                
                Modern switch syntax using arrows (->) which avoids the need for break statements.
                
                switch(day) {
                    case 1 -> System.out.println("Monday");
                    default -> System.out.println("Invalid");
                }
                
                
                14. Logical Operators
                
                Used to combine conditions: && (Logical AND), || (Logical OR), ! (Logical NOT).
                
                15. While Loops
                
                Repeats code as long as a condition remains true.
                while(x < 10) { x++; }
                
                16. For Loops
                
                Used when the number of iterations is known.
                for(int i = 0; i < 5; i++) { ... }
                
                17. Break & Continue
                
                Break: Exits the loop entirely.
                
                Continue: Skips the rest of the current iteration and moves to the next.
                
                18. Nested Loops
                
                A loop inside another loop. Commonly used for processing grids or tables.
                
                19. Methods
                
                Blocks of code that perform a specific task and only run when called. Defined with a return type, name, and parameters.
                
                20. Overloaded Methods
                
                Multiple methods with the same name but different parameters (different type, number, or order).
                
                21. Variable Scope
                
                Local Scope: Declared inside a method, only accessible there.
                
                Global/Class Scope: Declared in the class, accessible by all methods in that class.
                
                22. Arrays
                
                A collection of multiple values of the same type stored in a single variable with a fixed size.
                int[] numbers = {1, 2, 3};
                
                23. Enter User Input into an Array
                
                Using a loop to populate array indexes.
                
                for(int i = 0; i < arr.length; i++) {
                    arr[i] = scanner.nextInt();
                }
                
                
                24. Search an Array
                
                Iterating through an array to find if a specific value exists (Linear Search).
                
                25. Varargs (Variable Arguments)
                
                Allows a method to accept an indeterminate number of arguments using ....
                public void myMethod(int... numbers) { }
                
                26. 2D Arrays
                
                An array of arrays, representing a grid or matrix.
                int[][] matrix = new int[3][3];
                
                27. Object-Oriented Programming (OOP)
                
                A programming paradigm based on "objects" which contain data (fields) and code (methods).
                
                28. Constructors
                
                A special method used to initialize objects. It has the same name as the class and no return type.
                
                29. Overloaded Constructors
                
                Providing multiple constructors with different parameter lists to initialize objects in different ways.
                
                30. Array of Objects
                
                An array where each element is a reference to an object.
                Car[] garage = new Car[3];
                
                31. Static
                
                Keywords indicating a member belongs to the class itself rather than a specific instance.
                static int count;
                
                32. Inheritance
                
                The process where one class (subclass) acquires the properties and methods of another (superclass).
                class Dog extends Animal { }
                
                33. Super
                
                A keyword used to refer to the immediate parent class object (calls parent constructor or methods).
                
                34. Method Overriding
                
                When a subclass provides a specific implementation for a method already defined in its superclass.
                
                35. ToString Method
                
                A method inherited from the Object class that returns a string representation of an object. Usually overridden for debugging.
                
                36. Abstraction
                
                Hiding complex implementation details and showing only the necessary features using abstract classes.
                
                37. Interfaces
                
                A template that contains only abstract methods. Classes "implement" interfaces to inherit behaviors.
                
                38. Polymorphism
                
                The ability of an object to take on many forms.
                
                39. Runtime Polymorphism
                
                Also known as Dynamic Method Dispatch; the process where a call to an overridden method is resolved at runtime.
                
                40. Getters and Setters
                
                Public methods used to access (get) and update (set) the value of private variables (Encapsulation).
                
                41. Aggregation
                
                A "has-a" relationship where the child can exist independently of the parent (e.g., a Library has Books).
                
                42. Composition
                
                A "has-a" relationship where the child cannot exist without the parent (e.g., a House has Rooms).
                
                43. Wrapper Classes
                
                Classes that allow primitive data types to be accessed as objects (e.g., Integer, Double, Boolean).
                
                44. ArrayLists
                
                A resizable array found in java.util. It grows and shrinks dynamically.
                
                45. Exception Handling
                
                Using try, catch, finally, and throw to handle errors during execution without crashing the program.
                
                46. Write Files
                
                Using classes like FileWriter or BufferedWriter to save data to a text file.
                
                47. Read Files
                
                Using FileReader, BufferedReader, or Scanner to retrieve data from a file.
                
                48. Dates & Times
                
                Using the java.time API (e.g., LocalDate, LocalTime, LocalDateTime) for handling chronological data.
                
                49. Anonymous Classes
                
                A nested class that doesn't have a name, usually used to override a method of a class or interface on the fly.
                
                50. TimerTasks
                
                A task that can be scheduled for one-time or repeated execution by a Timer.
                
                51. Generics
                
                Allows types (classes and interfaces) to be parameters when defining classes, allowing for type-safe collections.
                
                52. HashMaps
                
                A collection that stores items in "Key/Value" pairs.
                HashMap<String, String> capitalCities = new HashMap<>();
                
                53. Enums
                
                A special "class" that represents a group of constants (unchangeable variables).
                
                54. Threading
                
                The process of executing a single thread (a small unit of a process) to perform a task.
                
                55. Multithreading
                
                Executing multiple threads concurrently to maximize CPU utilization.
                
                class MyThread extends Thread {
                    public void run() { // code }
                }
                
                """;
        try(FileWriter writer = new FileWriter(filePath)) {
            writer.write(textContent);
            System.out.println("yu ken de");
        }catch (FileNotFoundException e){
            System.out.println("Fayli hara qoyum?");
        }catch(IOException e){
            System.out.println("ay kant da");
        }
    }
}
