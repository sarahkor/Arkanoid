# Arkanoid game
A classic Arkanoid (brick breaker) game implemented in **Java**, built as part of Bar-Ilan University’s **Object-Oriented Programming** course.  
The project demonstrates OOP design, collision detection, game logic, and event-driven programming using the biuoop library.

## Features

-  Ball, paddle, and block mechanics  
-  Collision detection with geometric precision  
-  Score tracking  
-  Counters and listeners for real-time updates  
-  Simple 2D graphics and animation using `biuoop.jar`  
-  Designed with clean, modular OOP principles  

## How to Run the Game

### **Option 1: Using IntelliJ IDEA**
1. Open IntelliJ and select **File → Open → Arkanoid** (your project folder).  
2. Go to **File → Project Structure → Libraries → + → Java** and select `biuoop-1.4.jar`.  
3. Right-click the file `src/Ass5Game.java` → **Run 'Ass5Game.main()'**.  
4. Play the game!

---

### **Option 2: Using Apache Ant (from terminal)**

1. Open your terminal and go to the project folder
2. Compile the project using Ant:
   ``` bash
   ant compile
   ```
3. Run the game:
   ``` bash
   ant run
   ```
4. The game window should open. Use the keyboard arrows to move the paddle and keep the ball in play.
5. enjoy! 

## Requirements

- Java 8+
- Apache Ant (optional, for easier build)
- biuoop-1.4.jar library (included)
