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

  class Arbiter extends SportEntity {
    public Arbiter(String name) {
        super(name);
    }

    @Override
    public String getType() {
        return "Arbiter";
    }

    @Override
    public String toString() {
        return "Arbiter{name='" + getName() + "'}";
    }
}


