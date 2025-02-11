/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package roleplay;

/**
 *
 * @author menyh
 */
public abstract class Character {

    private String name;
    protected int hp;
    private int damage;

    public Character(String name, int hp, int damage) {
        this.name = name;
        this.hp = hp;
        this.damage = damage;
    }
    
    public int getDamage() {
        return this.damage;
    }

    public void damageBy(Character character) {
        this.hp -= character.getDamage();
    }

    public void weaken(double d) {
        this.hp /= d;
    }
}
