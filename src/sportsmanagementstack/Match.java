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

    class Match extends SportEntity {
    private Team homeTeam;
    private Team awayTeam;
    private Arbiter arbiter;

    public Match(String name, Team homeTeam, Team awayTeam, Arbiter arbiter) {
        super(name);
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.arbiter = arbiter;
    }

    public void startMatch() {
        System.out.println("🏆 بدء المباراة " + getName() +
                " بين " + homeTeam.getName() +
                " و " + awayTeam.getName() +
                " بقيادة الحكم " + arbiter.getName());

        System.out.println("\n📢 تشكيلة الفريق الأول:");
        printTeamHierarchy(homeTeam.getTeamHierarchy(), 1);

        System.out.println("\n📢 تشكيلة الفريق الثاني:");
        printTeamHierarchy(awayTeam.getTeamHierarchy(), 1);
    }

    private void printTeamHierarchy(TreeNode<SportEntity> node, int level) {
        System.out.println("  ".repeat(level) + "🔹 " + node.data);
        for (TreeNode<SportEntity> child : node.getChildren()) {
            printTeamHierarchy(child, level + 1);
        }
    }

    @Override
    public String getType() {
        return "Match";
    }

    @Override
    public String toString() {
        return "Match{name='" + getName() + "', homeTeam=" + homeTeam + ", awayTeam=" + awayTeam + ", arbiter=" + arbiter + "}";
    }
}
