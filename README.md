# Autocomplete Me

In this project you will write code that uses a modified version of binary search to implement an autocomplete algorithm. This project will help solidify your understanding of searching and sorting algorithms.

Here is the [project writeup](https://docs.google.com/document/d/1m5y-OdA6CqFiLWLHchwMcAQtHa-DS9O6vaqqeJD_Fzw/edit?usp=sharing).

## Code to Write

The project writeup describes the fields and methods you must add to the following classes:
- `Term.java`
- `DescendingWeightOrderComparator.java`
- `LexicographicOrderComparator.java`
- `PrefixLexicographicOrderComparator.java`
- `BinarySearchDeluxe.java`
- `InteractiveAutocomplete.java`

## Unit Testing

To test the functionality of your code, type the following in the console and press enter:
```
gradle test
```

## Running Without Unit Testing

There is a
`main` method inside of the class `InteractiveAutocomplete.java` that is empty. At the end of the project you will need to add code to make this method interactive. When you want to test the interactive aspect or your project, execute the following command:

```
bash run.bash $1 $2
```

This command still uses `gradle`, so you'll see a message about the build succeeding before seeing any output from your
code. Of course, this assumes your code has no syntax errors and successfully compiles. It cannot run if it cannot compile.

`$1` and `$2` are placeholders - you should replace those with the text file of valid queries and the number of terms to display (see assignment writeup for more details).

In the intermediate stages of the project you can also run this command to try to manually test different components of your project.

## Saving your work

Changes to files in a GitHub codespace are saved within that codespace automatically, but they are not saved to your repository automatically. You will only be able to see the changes in the codespace itself and not within the associated repository, but codespaces eventually get deleted after being inactive for too long. To save your work permanently, you need to commit and push your changes using command line `git` commands. This will present a bit of a technical hurdle, but hopefully you will become used to it in time.

```
git add *
git commit -m "Updated code"
git push
```

If these three commands do not all succeed, then your code is not in the repository yet. If any of these commands give errors indicating that the code cannot be added, committed, or pushed, then let me know so that I can help.
