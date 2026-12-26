package lab_project;

public class Main {

    public static void main(String[] args) {

        Question[] questions = {

            // Question 1 - Operators and precedence
            new Question(
                "What is the output of the following statements?\n" +
                "int a = 3, b = 4, c = 2, d = 3;\n" +
                "System.out.println(a + b * a - c * d);\n" +
                "System.out.println(a++);\n" +
                "System.out.println(-2 * c + d++);",
                
                //array of the choices
                new String[]{
                    "21, 3, -1",
                    "9, 3, -1",
                    "9, 4, 0",
                    "25, 3, 2"
                },
                1 //currect option
            ),

            // Question 2 - Switch statement
            new Question(
                "When ch = 'k', what is the final value of result?\n" +
                "switch (ch) {\n" +
                " case 'j': result = \"J\"; break;\n" +
                " case 'k': result = \"K\";\n" +
                " case 'l': result = \"L\"; break;\n" +
                " default: result = \"None\";\n" +
                "}",
                new String[]{
                    "J",
                    "K",
                    "L",
                    "None"
                },
                2
            ),

            // Question 3 - Logical operators
            new Question(
                "What is the value of the condition for any integer i?\n" +
                "if ((i < 12) && (i > 26))",
                new String[]{
                    "Always true",
                    "Value of i must be known",
                    "Always false",
                    "None of the above"
                },
                2
            ),

            // Question 4 - Boolean expressions
            new Question(
                "What is the output of the following code?\n" +
                "boolean a = false;\n" +
                "boolean b = false;\n" +
                "boolean c = false;\n" +
                "if (a || c && b)\n" +
                "    System.out.println(\"Hi\");\n" +
                "else if (a && b && c)\n" +
                "    System.out.println(\"Nothing\");\n" +
                "else if (a & (b = c))\n" +
                "    System.out.println(\"wrong\");\n" +
                "else\n" +
                "    System.out.println(b);",
                new String[]{
                    "Hi",
                    "Nothing",
                    "false",
                    "true"
                },
                2
            ),

            // Question 5 - Short-circuit evaluation
            new Question(
                "What will happen when this code runs?\n" +
                "boolean b1 = true;\n" +
                "if ((b1 == true) || place(true)) {\n" +
                "    System.out.println(\"Hello Crowle\");\n" +
                "}",
                new String[]{
                    "Compile time error",
                    "Hello Crowle",
                    "Borcetshire, Powick, Hello Crowle",
                    "No output"
                },
                1
            ),

            // Question 6 - For loop
            new Question(
                "How many times will the following loop execute?\n" +
                "for (int i = 3; i >= 1; i += 2)\n" +
                "    System.out.println(\"Hello\");",
                new String[]{
                    "1",
                    "0",
                    "3",
                    "Infinite"
                },
                3
            ),

            // Question 7 - While loop
            new Question(
                "What is the output of this while loop?\n" +
                "int n = 2;\n" +
                "while (n <= 32) {\n" +
                "    n = n * 2;\n" +
                "    System.out.println(n);\n" +
                "}",
                new String[]{
                    "2, 4, 8, 16, 32",
                    "4, 8, 16, 32",
                    "4, 8, 16, 32, 64",
                    "2, 4, 8, 16, 32, 64"
                },
                2
            ),

            // Question 8 - Labeled break
            new Question(
                "What is the output of the following code?\n" +
                "stop: {\n" +
                "    for (int i = 1; i < 5; i++) {\n" +
                "        for (int j = 1; j < 5; j++) {\n" +
                "            System.out.print(i + \" \");\n" +
                "            if (i % 2 != 0)\n" +
                "                break stop;\n" +
                "        }\n" +
                "    }\n" +
                "}",
                new String[]{
                    "1",
                    "1 1 1 1",
                    "1 2 3 4",
                    "2 2 2 2 4 4 4 4"
                },
                0
            ),

            // Question 9 - Static variable
            new Question(
                "What is the output?\n" +
                "static int i = 3;\n" +
                "for (int i = 1; i < 2; i++)\n" +
                "    System.out.print(i++);\n" +
                "for (int i = 1; i < 2; i++)\n" +
                "    System.out.print(++i);\n" +
                "for (int i = 0; i < 1; i++)\n" +
                "    System.out.print(i);\n" +
                "System.out.print(JavaApp.i);",
                new String[]{
                    "1203",
                    "1103",
                    "2203",
                    "1201"
                },
                0
            ),

            // Question 10 - Strings and methods
            new Question(
                "What is the output?\n" +
                "String str1 = \"johon\";\n" +
                "void piggy(String st2) {\n" +
                "    st2 = st2 + \"alison\";\n" +
                "    for (int i = 1; i < 3; i++)\n" +
                "        st2 = st2 + i;\n" +
                "    System.out.println(st2);\n" +
                "}\n" +
                "piggy(str1);\n" +
                "System.out.println(str1);",
                new String[]{
                    "johonalison12 then johon",
                    "johonalison123 then johonalison123",
                    "johonalison12 then johonalison12",
                    "johon12 then johon"
                },
                0
            ),

            // Question 11 - Variable shadowing
            new Question(
                "What is the output?\n" +
                "int y = 5;\n" +
                "int x = 3;\n" +
                "System.out.println(y);\n" +
                "System.out.println(x + y * 2);\n" +
                "y = x + (-x);\n" +
                "System.out.println(y);\n" +
                "System.out.println(x);",
                new String[]{
                    "5, 13, 0, 3",
                    "2, 6, 0, 2",
                    "5, 16, 0, 3",
                    "5, 13, 6, 3"
                },
                0
            ),

            // Question 12 - Arrays
            new Question(
                "What is the output?\n" +
                "int a[] = new int[4];\n" +
                "for (int i = 1; i < a.length; i++) {\n" +
                "    a[i] = i;\n" +
                "    System.out.print(a[i]);\n" +
                "}",
                new String[]{
                    "2104",
                    "0123",
                    "123",
                    "None of the above"
                },
                2
            ),

            // Question 13 - Constructors
            new Question(
                "Which statement is true regarding constructors in Java?",
                new String[]{
                    "Constructors cannot have a visibility modifier",
                    "Constructors can be inherited",
                    "Constructors can only have a primitive return type",
                    "Constructors are not inherited"
                },
                3
            ),

            // Question 14 - Static variables
            new Question(
                "What is the output?\n" +
                "static int j = 5;\n" +
                "Ex p = new Ex();\n" +
                "Ex d = new Ex();\n" +
                "p.calculate(10);\n" +
                "d.calculate(10);\n" +
                "int z = p.j + d.j;\n" +
                "System.out.println(z);\n\n" +
                "calculate(int x) {\n" +
                "    j = x * 2;\n" +
                "}",
                new String[]{
                    "40",
                    "20",
                    "80",
                    "10"
                },
                0
            ),

            // Question 15 - JVM and compiler
            new Question(
                "The Java compiler (javac) translates Java source code into:",
                new String[]{
                    "Assembler language",
                    "Byte code",
                    "Bit code",
                    "Machine code"
                },
                1
            )
        };

        // Create and start the quiz
        Quiz quiz = new Quiz(questions);
        quiz.startQuiz(); // from Quiz.java
    }
}
