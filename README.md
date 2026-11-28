# Number Guessing Game (Java)

A console-based number guessing game in Java where you try to guess a random number between **1 and 1,000** within **10 attempts**.

## How It Works

- Generates a random target number from `1` to `1000`.
- Allows up to **10 attempts** per round.
- Tells you whether the target number is greater or less than your guess after each try.
- Lets you exit early at any point by entering `0`.
- Reveals the target number if you use all 10 attempts without guessing it.

## Project Structure

```text
number-guessing-game-java/
├── .gitignore
├── README.md
└── src/
    └── Game.java
```

## How to Compile and Run

1. Make sure the **Java Development Kit (JDK)** is installed (`java -version`).
2. Compile `Game.java` (outputting `.class` files into `out/`):
   ```bash
   javac -d out src/Game.java
   ```
3. Run the program:
   ```bash
   java -cp out Game
   ```
