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

 abstract class SportEntity {
    private String name;

    public SportEntity(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract String getType(); // سلوك مجرد لتحديد النوع
}


