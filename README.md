# Number Guessing Game

A simple Java console-based game where the player tries to guess a randomly generated number within a limited number of attempts.

## Features

- Generates a random number between 0 and 999
- User selects the number of chances
- Provides hints after each guess:
  - "Higher" if the guess is too low
  - "Lower" if the guess is too high
- Displays a success or failure message at the end

## Technologies Used

- Java
- Scanner Class
- Object-Oriented Programming Basics

## How to Run

### Compile

```bash
javac guess.java
```

### Run

```bash
java guess
```

## Example Output

```text
guess the number between 0 and 1000
enter your guess
5
you have 5 chances to guess the number

500
higher

800
lower

700
higher

750
lower

723
congratulations you guessed the number
```

## Project Structure

```text
Number Guessing Game/
├── guess.java
└── README.md
```

## Future Improvements

- Add difficulty levels
- Validate user input
- Show remaining attempts
- Allow the player to play multiple rounds
- Add score tracking

## Author

Suryansh Pandey
Helped by -https://roadmap.sh/projects/number-guessing-game
