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

   class Coach extends SportEntity {
    private int experienceYears;

    public Coach(String name, int experienceYears) {
        super(name);
        this.experienceYears = experienceYears;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    @Override
    public String getType() {
        return "Coach";
    }

    @Override
    public String toString() {
        return "Coach{name='" + getName() + "', experienceYears=" + experienceYears + "}";
    }
}


