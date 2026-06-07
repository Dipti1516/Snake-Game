package snakegame;

import javax.swing.*;

public class SnakeGame extends JFrame//(Jframe is a class in the javax.swing package that provides a window on which we can add components)
 {
    
    SnakeGame() {
        super("Snake Game");
        add(new Board());
        pack();
        
        setLocationRelativeTo(null);
        setResizable(false);
    }

    public static void main(String[] args) {
        new SnakeGame().setVisible(true);
    }
}
// 

// cd ".\Snake-Game\Snake Game\src"
// javac snakegame\SnakeGame.java
// java snakegame.SnakeGame
