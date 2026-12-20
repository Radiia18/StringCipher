# Project: String Encryption and Decryption

**Prepared By:**
Radiya Muratova
2nd year student, IT & Business College Ala-Too

## Contents

* [Presentation](#presentation-link)
* [Video](#video-link)
* [Description](#description)
* [Project Structure](#project-structure)
* [Algorithms](#algorithms)
* [Java Concepts](#java-concepts)
* [How to Run](#how-to-run)
* [Screenshots](#screenshots)
* [Tests](#tests)
* [Challenges and Solutions](#challenges-and-solutions)
* [Possible Improvements](#possible-improvements)
* [Conclusion](#conclusion)

## Presentation Link

Click [here](https://claude.ai/artifact/TF2grNpT1kvKE4wnfTw3DG) to open my presentation.

## Video Link

Click [here](ADD-VIDEO-LINK-HERE) to watch my project demonstration.

## Description

This project is about String Encryption and Decryption.
The program is written in Java and works in the console.
The main purpose of this project is to encrypt and decrypt text messages using three classical algorithms: Caesar Cipher, Vigenère Cipher and Atbash Cipher.

The program allows users to:

* Encrypt text using Caesar Cipher with a key chosen by the user.
* Decrypt text using Caesar Cipher.
* Encrypt text using Vigenère Cipher with a keyword.
* Decrypt text using Vigenère Cipher.
* Encrypt and decrypt text using Atbash Cipher (the alphabet is mirrored, so no key is needed).
* Break a Caesar message without knowing the key by trying all 25 possible keys (brute force).
* Read a task from a text file and write the result to another file.

The program also preserves uppercase and lowercase letters and keeps spaces, numbers, and punctuation unchanged. If the user enters a wrong key or a wrong number, the program shows an error message and does not crash.

The program has a simple text menu. The user types the number of an option, enters the text and the key, and gets the result on the screen. The menu has seven working options and one option to exit.

## Project Structure

The source code is in the `src` folder and is divided into four classes. Each class has one job.

* `Ciphers.java` — the "brain" of the program. It contains all the encryption algorithms. These functions only receive text and a key and return the result. They never print anything and never read from the keyboard.
* `FileHandler.java` — works with files. It reads the input file, sends the data to `Ciphers` and writes the result to the output file.
* `Main.java` — the menu. It talks to the user, asks for the text and the key, and calls the functions from `Ciphers`.
* `TestRunner.java` — runs all test cases automatically and compares the real results with the expected results.

The `tests` folder has three subfolders: `input` (test files), `expected` (correct answers) and `output` (real results created by the program). The `screenshots` folder contains the pictures used in this README.

The main design idea is that the encryption logic is separated from input and output. Because of this, the same functions are used by the menu, by the file mode and by the tests. The project contains 24 methods, while the assignment requires at least 10.

## Algorithms

### 1. Caesar Cipher

Caesar Cipher is an encryption algorithm that shifts each English letter by a fixed number of positions in the alphabet.

For example:

* Original text: HELLO
* Key: 3
* Encrypted text: KHOOR

During decryption, each letter is shifted backward using the same key. In the code this is done by encrypting with the negative key, so no second algorithm is needed.

Every letter has a number: A is 0, B is 1 and Z is 25. The new number is calculated like this:

```
new number = (old number + key) mod 26
```

The alphabet works like a circle, so after Z comes A again. Keys bigger than 26 and negative keys also work. For example, the key 29 gives the same result as the key 3.

### 2. Vigenère Cipher

Vigenère Cipher uses a keyword instead of one numerical key.

Each letter of the keyword determines the shift for the corresponding message letter. The keyword repeats until the entire message is processed.

For example:

* Original text: HELLO
* Keyword: KEY
* Encrypted text: RIJVS

Here K gives the shift 10, E gives 4 and Y gives 24. The two letters L in HELLO become different letters (J and V), because their shifts are different. This is why Vigenère is harder to break than Caesar.

During decryption, the same keyword is used to restore the original message. A separate counter called `keyIndex` moves to the next keyword letter only after a real letter. Because of this, spaces and punctuation marks do not use up letters of the keyword.

### 3. Atbash Cipher

Atbash Cipher mirrors the alphabet: A becomes Z, B becomes Y, C becomes X and so on.

For example:

* Original text: Hello
* Encrypted text: Svool

This cipher has no key. If the same operation is applied twice, the original text comes back, so the same function is used for encryption and decryption.

### 4. Brute Force for Caesar Cipher

If the key is unknown, the program tries all keys from 1 to 25 and prints every possible result. The user then reads the lines and finds the one that makes sense. This works because Caesar Cipher has only 25 useful keys.

### Complexity

Every cipher goes through the text only once, so the running time is O(n), where n is the length of the text. Brute force is O(25 · n).

## Java Concepts

During this project, I used the following Java concepts:

* `String` — to store messages and keywords.
* `char` — to process individual characters.
* `Scanner` — to read user input.
* `StringBuilder` — to build encrypted and decrypted messages.
* `for` loops — to process each character.
* `while` loops — to repeat the program menu and to ask again after a wrong input.
* `if/else` — to check conditions.
* `switch` — to choose a menu option and an algorithm.
* `Math.floorMod` — to handle alphabet wraparound, including negative numbers.
* `try/catch` and exceptions — to handle wrong input without crashing.
* `List` — to store the lines read from a file.
* `Files` and `Paths` — to read and write files.
* `static` methods and several classes — to keep the code organized.

## How to Run

In IntelliJ IDEA, open the project folder and mark the `src` folder as Sources Root. Run `Main.java` to start the program or `TestRunner.java` to run all tests. For `TestRunner`, the working directory must be the project root.

From the command line:

```
javac -d out src/*.java
java -cp out Main
java -cp out TestRunner
```

### File Format

In file mode and in all tests, the input file has four parts:

* Line 1: the mode, `ENCRYPT` or `DECRYPT`.
* Line 2: the algorithm, `CAESAR`, `VIGENERE` or `ATBASH`.
* Line 3: the key (a single `-` for `ATBASH`).
* Line 4 and below: the text, which can have several lines.

Example:

```
ENCRYPT
CAESAR
3
Hello, World!
```

The result file will contain:

```
Khoor, Zruog!
```

## Screenshots

Main Menu

![Main Menu](screenshots/menu.png)

Caesar Encryption and Decryption

![Caesar](screenshots/caesar.png)

Vigenère Encryption and Decryption

![Vigenere](screenshots/vigenere.png)

Atbash Cipher

![Atbash](screenshots/atbash.png)

Brute Force

![Brute Force](screenshots/bruteforce.png)

File Mode

![File Mode](screenshots/file_mode.png)

Invalid Keyword

![Invalid Keyword](screenshots/invalid_key.png)

Test Results

![Tests](screenshots/tests.png)

## Tests

I prepared 14 test cases to check whether the program works correctly.

The tests cover:

1. Caesar encryption with key 3.
2. Caesar decryption.
3. Caesar cipher with a key bigger than 26 (key 29 works like key 3).
4. Caesar cipher with a negative key.
5. Caesar cipher with key 0 (the text stays the same).
6. Caesar encryption with numbers, spaces, and symbols.
7. Vigenère encryption (the classic example ATTACKATDAWN with the key LEMON).
8. Vigenère decryption of the same example.
9. Vigenère encryption with mixed uppercase and lowercase letters, a lowercase key, and punctuation.
10. Vigenère decryption with an uppercase key.
11. Atbash encryption.
12. Atbash decryption.
13. A text that has no letters at all.
14. A text with two lines.

All test cases are saved in separate input and output files. Each test has an input file in `tests/input` and an expected result in `tests/expected` with the same name. When `TestRunner` is started, it saves the real result of each test in `tests/output` and prints PASS or FAIL. All 14 tests pass.

## Challenges and Solutions

* **Negative numbers.** The `%` operator in Java gives a negative result for negative numbers, which broke negative keys and decryption. I solved it with `Math.floorMod`.
* **Vigenère key and spaces.** At first, spaces and commas used up letters of the keyword and the result was wrong. I added a separate counter `keyIndex` that moves only after a letter.
* **Keeping the text look.** Uppercase and lowercase letters, digits and symbols had to be saved. The program shifts only the ranges A–Z and a–z and returns every other character unchanged.
* **Wrong user input.** The program crashed when the user typed letters instead of a number or used a bad keyword. I added `try/catch`, key validation and repeated questions.
* **Testing.** Checking every case by hand took too much time. I created a file format for requests and an automatic `TestRunner`.

## Possible Improvements

* Support for the Cyrillic alphabet (33 letters instead of 26).
* A substitution cipher with a random alphabet.
* Encrypting whole files, not only short messages.
* A graphical user interface instead of the console menu.
* Frequency analysis to break the Vigenère cipher.

## Conclusion

In conclusion, this project helped me understand how strings and characters work in Java.

I successfully implemented three encryption algorithms: Caesar Cipher, Vigenère Cipher and Atbash Cipher. I also added a brute force breaker for Caesar Cipher and a file mode.

I practiced using methods, loops, conditions, `StringBuilder`, `Scanner`, file reading and writing, exception handling, and character operations. I also learned why it is useful to separate the program logic from input and output, and how automatic tests help to find mistakes quickly.

The project contains 24 methods and 14 test cases, and all tests pass.

Overall, this assignment improved my Java programming skills and helped me understand the basic principles of encryption and decryption.
