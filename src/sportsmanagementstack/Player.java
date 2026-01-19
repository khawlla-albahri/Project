/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sportsmanagementstack;

/**
 *
 * @author Elite
 */

    class Player extends SportEntity {
    private int age;
    private String position;

    public Player(String name, int age, String position) {
        super(name);
        this.age = age;
        this.position = position;
    }

    public int getAge() {
        return age;
    }

    public String getPosition() {
        return position;
    }

    @Override
    public String getType() {
        return "Player";
    }

    @Override
    public String toString() {
        return "Player{name='" + getName() + "', age=" + age + ", position='" + position + "'}";
    }
}

