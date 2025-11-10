// This is a class declaration. 'A' is the name of the class.
// In Java, every program must be organized into classes
class A {
    // This is a static block. It gets executed when the class is loaded into memory,
    // even before the main method is called. It runs only once when the class is first used.
    static {
        System.out.println("Hello world_1");
    }

    // This is the main method - the entry point of any Java program
    // public: This method can be accessed from outside the class
    // static: This method belongs to the class itself, not to any specific instance(object) of the class
    // void: This method doesn't return any value
    // main: This is the name of the method that JVM looks for to start the program
    // String[] args:BASICALLY PARAMETERS ->  Command line arguments passed to the program as an array of strings
    public static void main(String[] args) {
        // System.out.println: A method to print text to the console
        // System: A built-in class that provides access to the system
        // out: The standard output stream
        // println: A method that prints the text and adds a new line
        System.out.println("Hello world");
    }
}