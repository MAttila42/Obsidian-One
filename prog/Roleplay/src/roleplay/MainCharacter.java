/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package roleplay;

/**
 *
 * @author menyh
 */
public class MainCharacter extends Character {

    private double defense;

    public MainCharacter(double defense, String name, int hp, int damage) {
        super(name, hp, damage);
        this.defense = defense;
    }

    @Override
    public void damageBy(Character character) {
        super.damageBy(character);
        character.weaken(this.defense);
    }
}
