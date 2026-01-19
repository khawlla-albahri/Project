/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sportsmanagementstack;

import java.util.LinkedList;
import java.util.Queue;

/**
 *
 * @author Elite
 */

 
     public class Main {
    public static void main(String[] args) {
        // إنشاء المدربين
        Coach coachA = new Coach("John Doe", 5);

        // إنشاء الفريق
        Team teamA = new Team("Team A", coachA);
        teamA.addPlayer(new Player("Player 1", 25, "Forward"));
        teamA.addPlayer(new Player("Player 2", 22, "Midfielder"));
        teamA.addPlayer(new Player("Player 3", 28, "Defender"));

        // عرض التشكيلة قبل الحذف
        System.out.println("\n تشكيلة الفريق قبل الحذف:");
        printTeamHierarchy(teamA.getTeamHierarchy(), 1);

        //  حذف لاعب معين
        teamA.removePlayer("Player 2");

        //  عرض التشكيلة بعد الحذف
        System.out.println("\n تشكيلة الفريق بعد الحذف:");
        printTeamHierarchy(teamA.getTeamHierarchy(), 1);
    }

    // دالة طباعة الشجرة
    private static void printTeamHierarchy(TreeNode<SportEntity> node, int level) {
        System.out.println("  ".repeat(level) + " . " + node.data);
        for (TreeNode<SportEntity> child : node.getChildren()) {
            printTeamHierarchy(child, level + 1);
        }
    }
}

