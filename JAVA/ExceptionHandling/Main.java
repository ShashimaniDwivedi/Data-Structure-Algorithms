import java.util.*;
/* public class Main {
    public static void main(String[] args) {

        int a = 6;
        int b = 0;
        try {
            int res = a / b;
        } 
            //Catch the most specific exception first and the most general exception last.
            catch (Exception obj) {
            System.out.println("Exception occur");
        } //give error unreachable code
            catch (ArithmeticException obj) {
            System.out.println("Cannot divide by zero");
        }

    }
} */

/* public class Main {
    public static void main(String[] args) {

        int a = 6;
        int b = 0;
        try {
            int res = a / b;
        } catch (Exception obj) {
            System.out.println("Exception occur");
        } finally {
            System.out.println("Code Executed Successfuly");
        }

    }
}
 */

/*public class Main {
    public static void main(String[] args) {

        int a = 6;
        int b = 0;
        try {
            int res = a / b;
        } catch (ArithmeticException obj) {
            System.out.println("Cannot divide by zero");
        } catch (NullPointerException obj) {
            System.out.println("Null Pointer");
        } catch (ArrayIndexOutOfBoundsException obj) {
            System.out.println("Array Index out of bound");
        } catch (ClassCastException obj) {
            System.out.println("Class Cast Exception");
        }

    }
}*/

import java.util.*;

/* public class Main {
    public static void main(String[] args) {

        int a = 6;
        int b = 0;
        // try with finally are generally used to close resources
        Scanner sc = new Scanner(System.in);
        try {
            int num = sc.nextInt();
            int r = a / num;// if num==0 error occur and we want to close resource
            // irrespectiveof error occur or not
        } finally {
            sc.close();
            System.out.println("Code Executed Successfully");
        }

    }
} */

// try with resource

/* import java.util.*;

public class Main {
    public static void main(String[] args) {

        int a = 6;
        int b = 0;
        // it does not require finally
        // it close resource irrespective of error occcur or not
        try (Scanner sc = new Scanner(System.in)) {
            int res = a / b;
        }

    }
} */

/*public class Main {
    
      static int test() {
      try {
      return 10;
      } finally {
      System.out.println("Finally");
      }
      }
    

    static void test() {
        try {
            throw new RuntimeException("Original");
        } finally {
            return;
        }
        // here finally override the exception
    }

    public static void main(String[] args) {
        // System.out.println(test());
        test();
    }
}*/

// finally
// 10

/*public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("Outer try starts");

            try {
                int x = 10 / 0;
            } catch (NullPointerException e) {
                System.out.println("Inner catch");
            }

            System.out.println("Outer try ends");

        } catch (ArithmeticException e) {
            System.out.println("Outer catch");
        }

        System.out.println("Program ends");
    }
}
*/
// custom Exception
/* 
public class Main {
    public static void main(String[] args) {
        int a = 6;
        int b = -2;
        try {
            if (a / b < 0)
                throw new ArithmeticException("Negative number");
            System.out.println(a / b);

        } catch (ArithmeticException e) {
            System.out.println("Cannot Divideby zero/Negative number" + e);
        } finally {
            System.out.println("Program ends");
        }
    }
}
*/
/* 
public class Main {
    static class MyException extends Exception {
        MyException(String msg) {
            super(msg);
        }
    }

    public static void main(String[] args) {
        int a = 6;
        int b = -2;
        try {
            if (a / b < 0)
                throw new MyException("Negative number");
            System.out.println(a / b);

        } catch (MyException e) {
            System.out.println("Cannot Divide by zero/Negative number" + e);
        } finally {
            System.out.println("Program ends");
        }
        System.out.println("After finally");
    }
}*/
/* 
public class Main {
    static int test() {
        try {
            System.out.println("Inside try");
            return 10;
        } catch (Exception e) {
            return 20;
        } finally {
            System.out.println("Inside finally");
        }
    }

    public static void main(String[] args) {
        System.out.println(test());
    }
}*/

// Declaring Exception (Ducking)
/* 
class Main {
    static void checkAge(int age) throws Exception {
        if (age < 18) {
            throw new Exception("Not eligible");
        }
        System.out.println("Eligible");
    }

    public static void main(String[] args) {
        try {
            checkAge(16);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}*/

//JVM will not handle exception

/* class Main {
    static void checkAge(int age) throws Exception {
        if (age < 18) {
            throw new Exception("Not eligible");
        }
        System.out.println("Eligible");
    }

    public static void main(String[] args) throws Exception {
        checkAge(16);
    }
} */

import java.io.*;

public class Main {

    // Low-level method: reads a file
    static void readFile() throws IOException {
        System.out.println("Reading file...");
        throw new IOException("File not found");
    }

    // Business logic: passes the exception upward
    static void processData() throws IOException {
        System.out.println("Processing data...");
        readFile();
    }

    // Application layer: decides how to respond
    static void startApplication() {
        try {
            processData();
        } catch (IOException e) {
            System.out.println("Application error: " + e.getMessage());
            System.out.println("Please select another file.");
        }
    }

    public static void main(String[] args) {
        startApplication();
    }
}
