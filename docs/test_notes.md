# Some Problems I Found in the Program

## Problem 1 "_solved_"
When I run commands like `clear`, `add`, or other commands, and then try to use `exit`, the program asks me twice whether I want to save or not.

**Expected behavior:**  
It should only ask once when exiting without saving.

---

## Problem 2 "_solved_"
When I press **Ctrl + D**, many errors are displayed.

**Expected behavior:**  
The program should handle this case properly and validate the input to prevent errors.

---

## Problem 3 "_solved_"
When entering a birthday, the program accepts future dates or invalid ages (e.g., under or over 18).

**Expected behavior:**  
There should be validation to compare the entered date with today’s date and ensure the age is valid (e.g., at least 18 and not in the future).

---

## Problem 4 "_solved_"
If I make a mistake while editing the data file (XML), the program crashes or behaves incorrectly.

**Expected behavior:**  
A validation class should be implemented to check the XML file format and display an error message if the file is invalid or corrupted.

---

## Problem 5 _solved_
The issue occurs when entering input for the location.

**Expected behavior:**
If I enter a number or any string other than “y” or “n”, the program should display an error message saying that only “y” or “n” are allowed.

---


## Problem 6 _NOT solved_
i forgot styling filter_starts_with_name, head, remove_head
**Expected behavior:**
