# Number Guess Game: Brighten Sun


## Update Version 1.3:
I added a hashmap and file to store scores and ranges for the computer and human. It takes the best score for every range and person.

Key Change: Storing Range and High Score of computer

Here is the file format
File Format:
```
7               <- Number of elements
:126 7           key -> {name}:{range}           {val} <- val  no name means computer
brighten:99 9
Brighten:99 4
:138 7
asdf:41 6
asdf:99 4
brighten:9 2
```

Test Case of Code:
```
Hi! What is your name?
brighten
Would you like to play the numberguess game? y for yes, n for no, and m for the secret minigame.
y
Enter the Range. These numbers are increasing and inclusive.
Enter the First Number
1
Thanks for the Number. It is 1.
Enter Your Last number
100
Okay, I have gotten the range. It is from 1 to 100 inclusive.
Please guess a number!
75
The Number You Guessed is Too Big!
Please guess a number!
25
The Number You Guessed is Too Small!
Please guess a number!
60
The Number You Guessed is Too Big!
Please guess a number!
30
The Number You Guessed is Too Small!
Please guess a number!
50
The Number You Guessed is Too Small!
Please guess a number!
55
The Number You Guessed is Too Big!
Please guess a number!
52
The Number You Guessed is Too Small!
Please guess a number!
54
The Number You Guessed is Too Big!
Please guess a number!
53
You Got the Number! Congratulations!
It took you 9 guesses to find the number. Thanks for Playing!
Would you like to play the numberguess game? y for yes, n for no, and m for the secret minigame.
m
Welcome to the secret minigame
Here, I will guess the number
Think of a number between 150 and 956 inclusive.
Is the number 553?
Enter h for higher, l for lower, and v if I got it.
l
Is the number 351?
Enter h for higher, l for lower, and v if I got it.
l
Is the number 250?
Enter h for higher, l for lower, and v if I got it.
l
Is the number 199?
Enter h for higher, l for lower, and v if I got it.
l
Is the number 174?
Enter h for higher, l for lower, and v if I got it.
l
Is the number 161?
Enter h for higher, l for lower, and v if I got it.
l
Is the number 155?
Enter h for higher, l for lower, and v if I got it.
l
Is the number 152?
Enter h for higher, l for lower, and v if I got it.
l
Is the number 150?
Enter h for higher, l for lower, and v if I got it.
h
Is the number 151?
Enter h for higher, l for lower, and v if I got it.
v
Let's go! It took me 10 guesses.
Would you like to play the numberguess game? y for yes, n for no, and m for the secret minigame.
m
Welcome to the secret minigame
Here, I will guess the number
Think of a number between 681 and 819 inclusive.
Is the number 750?
Enter h for higher, l for lower, and v if I got it.
h
Is the number 785?
Enter h for higher, l for lower, and v if I got it.
h
Is the number 802?
Enter h for higher, l for lower, and v if I got it.
h
Is the number 811?
Enter h for higher, l for lower, and v if I got it.
l
Is the number 806?
Enter h for higher, l for lower, and v if I got it.
l
Is the number 804?
Enter h for higher, l for lower, and v if I got it.
l
Is the number 803?
Enter h for higher, l for lower, and v if I got it.
v
Let's go! It took me 7 guesses.
The best score this run for you was 9 with range 99.
The best score for the computer this run was 7 with range 138.
These are the all times scores.
The computer got a score of 7 when guessing with range 126
brighten got a score of 9 when guessing with range 99
Brighten got a score of 4 when guessing with range 99
The computer got a score of 7 when guessing with range 138
asdf got a score of 6 when guessing with range 41
asdf got a score of 4 when guessing with range 99
brighten got a score of 2 when guessing with range 9
```

## Update Version 1.2:
I added best of 3 so the game runs three times and shows your high score and range.

## Update Version 1.1:
I moved the game to a different class.

## Reflection:
I used recursion because I needed to call the function again if the guess was wrong to guess again or if there was some error with the range so that I could give the user another chance. I had some trouble detecting if a value is an integer for the range and guess, but I solved it after looking at previous code and realizing that I had to move the scanner to the next line. If I had more time, I already made a part where the computer guesses a value that you make, so I would make it a competition for who guesses it in less time. I also would've found away to solve the scanner error.


## Test Cases

## Human Guessing:
### Test Case 1: Not a number in range

```
Enter the First Number
hello
Stop Fooling Around and Enter a Real Number
```

```
Enter Your Last number
bye 
Stop Fooling Around and Enter a Real Number
```


### Test Case 2: Highest number is smaller than lowest number in range

```
Enter the Range. These numbers are increasing and inclusive.
Enter the First Number
1
Thanks for the Number. It is 1.
Enter Your Last number
-1
Your last number if smaller than or equal to your first number. Stop goofing around. Enter two new numbers.
```

### Test Case 3: The guess is not in range

```
Enter the Range. These numbers are increasing and inclusive.
Enter the First Number
1
Thanks for the Number. It is 1.
Enter Your Last number
5
Okay, I have gotten the range. It is from 1 to 5 inclusive.
Please guess a number!
6
The Number You Guessed is Too Big!
Buddy, you just wasted a guess. Thats not in the boundaries. Womp Womp!
```

### Test Case 4: Not a number in guess

```
Please guess a number!
hi     
Stop Fooling Around and Enter a Real Number
```

## Computer Guessing

### Test Case 5: Command is not h, v, l

```
Enter h for higher, l for lower, and v if I got it.
m
I didn't understand that.
```

### Test Case 6: Actual number not in range

```
Welcome to the secret minigame
Here, I will guess the number
Think of a number between 321 and 621 inclusive.
Is the number 471?
Enter h for higher, l for lower, and v if I got it.
l
Is the number 395?
Enter h for higher, l for lower, and v if I got it.
l
Is the number 357?
Enter h for higher, l for lower, and v if I got it.
l
Is the number 338?
Enter h for higher, l for lower, and v if I got it.
l
Is the number 329?
Enter h for higher, l for lower, and v if I got it.
l
Is the number 324?
Enter h for higher, l for lower, and v if I got it.
l
Is the number 322?
Enter h for higher, l for lower, and v if I got it.
l
Is the number 321?
Enter h for higher, l for lower, and v if I got it.
l
That doesn't make sense. Let's do this again.
```

### Test Case 7: In play, input is not y, n, m

```
Would you like to play the numberguess game? y for yes, n for no, and m for the secret minigame.
1
I didn't get it.
```
