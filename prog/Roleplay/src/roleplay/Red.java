/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package roleplay;

/**
 *
 * @author menyh
 */
public class Red extends Dragon {

    public Red(String name, int hp, int damage) {
        super(name, hp, damage);
    }
    
    @Override
    public void damageBy(Character character) {
        if (character.getDamage() > 60) {
            super.damageBy(character);
        }
    }
}
