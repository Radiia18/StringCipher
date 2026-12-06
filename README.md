Overview

This project is a console program written in Java that encrypts and decrypts text messages. It was made for the string processing project assignment. The user types a message, chooses an algorithm and a key, and the program returns the encrypted or decrypted text.

The program supports three classic ciphers. The first one is the Caesar cipher, where every letter is moved forward by the same number of places in the alphabet, and the number is the key chosen by the user. The second one is the Vigenere cipher, where the shift is not the same for every letter but is taken from a keyword. The third one is the Atbash cipher, where the alphabet is mirrored, so A becomes Z, B becomes Y and so on.

Besides the three ciphers, the program has two extra features. The first is a brute force breaker for the Caesar cipher, which shows all possible decryptions when the key is unknown. The second is a file mode, where the program reads its task from a text file and writes the result into another file.

Only English letters are encrypted. Upper and lower case are kept as they are, and digits, spaces and punctuation marks are not changed. For example, "Hello, World!" with the Caesar key 3 becomes "Khoor, Zruog!".

How to use the program

When the program starts it shows a menu. The user types the number of an option and presses Enter. Option 1 encrypts text with the Caesar cipher and option 2 decrypts it. Options 3 and 4 do the same with the Vigenere cipher. Option 5 uses the Atbash cipher, which works the same way for encryption and decryption. Option 6 tries to break a Caesar message without knowing the key. Option 7 processes a file. Option 0 closes the program.

Here is a short example of a session:

Choice: 1
Enter text: Hello, World!
Enter key (shift): 3
Result: Khoor, Zruog!

If the user types letters where a number is expected, the program asks again. If the Vigenere key is empty or contains something other than English letters, the program shows an error message instead of crashing.

How to run

In IntelliJ IDEA, open the project folder and mark the src folder as Sources Root. Then open Main.java and run it to start the menu, or open TestRunner.java and run it to check all tests. For TestRunner the working directory must be the project root, otherwise the program cannot find the tests folder.

From the command line, the project can be compiled and started like this:

javac -d out src/*.java
java -cp out Main
java -cp out TestRunner

The first command compiles all files, the second starts the menu and the third runs all tests.

Project structure

The source code is in the src folder and is split into four classes, and each class has one clear job.

Ciphers.java contains all the encryption algorithms. The functions in this file only receive text and a key and return the result. They never print anything and never read from the keyboard, so they can be reused anywhere.

FileHandler.java is responsible for files. It reads a request file, passes the data to the ciphers and writes the result to an output file. It does not know how the ciphers work.

Main.java is the menu. It talks to the user, asks for the text and the key, and calls the functions from Ciphers.

TestRunner.java runs all tests automatically. It reads every file from tests/input, runs it, saves the real result into tests/output and compares it with the file of the same name in tests/expected. For each test it prints PASS or FAIL and at the end it prints the total.

The tests folder has three subfolders: input, expected and output. The screenshots folder contains the pictures used in this README.

The main idea of the design is that the encryption logic is separated from input and output. Thanks to this, the same functions are used by the menu, by the file mode and by the tests. The whole project has 24 functions, while the assignment asks for at least 10.

Algorithms and data structures

All ciphers are based on one idea: every letter has a number in the alphabet, where A is 0, B is 1 and Z is 25. To shift a letter, the program adds the shift to this number and takes the remainder of the division by 26, so the alphabet works like a circle and after Z comes A again. The function shiftChar does exactly this:

java
return (char) ('A' + Math.floorMod(c - 'A' + shift, 26));

The program uses Math.floorMod instead of the usual percent operator. In Java the expression -3 % 26 gives -3, which is not a valid letter number, while Math.floorMod(-3, 26) gives 23. Because of this, negative keys and decryption work correctly.

The Caesar cipher shifts every letter by the same key. Decryption is the same operation with the key taken with a minus sign, so there is no separate decryption algorithm. Keys larger than 26 also work, because a key of 29 gives the same result as a key of 3.

The Vigenere cipher uses a keyword. Each letter of the keyword gives a shift (A is 0, B is 1 and so on), and the keyword is repeated as many times as needed. A separate counter called keyIndex moves to the next keyword letter only after a real letter of the text. This is important because spaces and punctuation marks must not use up letters of the key. One private function handles both directions: a direction value of 1 encrypts and a value of -1 decrypts.

The Atbash cipher replaces each letter with the letter on the opposite side of the alphabet. If the same operation is applied twice, the original text comes back, so the cipher is its own inverse.

The brute force breaker simply tries all keys from 1 to 25 and prints every result. The user then looks for the line that makes sense. This works only because the Caesar cipher has very few possible keys. The Vigenere cipher has millions of possible keys, so this method does not work for it.

The data structures are simple. Strings and StringBuilder are used to build the result text. A List of strings holds the lines read from a file. Characters are treated as numbers to calculate the new letters. Every cipher goes through the text only once, so the running time is linear, which means it grows in direct proportion to the length of the text.

File format

In file mode, and in all tests, the input file has a fixed format. The first line is the mode, either ENCRYPT or DECRYPT. The second line is the algorithm, which is CAESAR, VIGENERE or ATBASH. The third line is the key; for ATBASH a single dash is written because this cipher has no key. The fourth line and all the following lines are the text, which can be several lines long.

Example of an input file:

ENCRYPT
CAESAR
3
Hello, World!

The output file then contains:

Khoor, Zruog!
Tests

The project has 14 test cases. Every test is stored in two files with the same name: the input file in tests/input and the expected result in tests/expected. When TestRunner is started, it also writes the real result of each test to tests/output.

The tests cover normal and special cases. Tests 1 and 2 check normal Caesar encryption and decryption. Test 3 uses a key larger than 26, test 4 uses a negative key and test 5 uses the key 0, which must leave the text unchanged. Test 6 checks that digits and symbols are not changed. Tests 7 and 8 use the classic Vigenere example, where ATTACKATDAWN with the key LEMON becomes LXFOPVEFRNHR, and its decryption. Test 9 checks a lowercase key, mixed case text and punctuation, and test 10 decrypts the result using an uppercase key. Tests 11 and 12 check Atbash in both directions. Test 13 uses a text that has no letters at all, and test 14 uses a text with two lines.

All 14 tests pass.

Challenges and solutions

The first problem was negative numbers. The percent operator in Java returns negative values for negative input, which broke negative keys and decryption. This was solved with Math.floorMod.

The second problem was the Vigenere key. At first, spaces and commas in the text used up letters of the key and the result was wrong. This was solved by adding a separate keyIndex counter that moves only when a letter is encrypted.

The third problem was keeping the original look of the text. Upper and lower case had to be saved and symbols had to stay in place, so the program shifts only the ranges A to Z and a to z and returns every other character unchanged.

The fourth problem was wrong user input, which made the program crash. This was solved with try and catch blocks, key validation and repeated questions when a number is expected.

The last problem was testing. Checking the program by hand was slow, so a file format for requests and an automatic TestRunner were created.