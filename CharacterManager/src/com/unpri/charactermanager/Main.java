
package com.unpri.charactermanager;

import javax.swing.SwingUtilities;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.view.MainWindow;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            CharacterManager manager = new CharacterManager();

            manager.addCharacter(
                new Character("Archer", CharacterType.ARCHER, 10)
            );

            manager.addCharacter(
                new Character("Knight", CharacterType.WARRIOR, 20)
            );

            manager.addCharacter(
                new Character("Mage", CharacterType.MAGE, 30)
            );

            manager.addCharacter(
                new Character("Assassin", CharacterType.ASSASSIN, 40)
            );

            manager.addCharacter(
                new Character("Paladin", CharacterType.TANK, 50)
            );

            new MainWindow(manager);
        });
    }
}
