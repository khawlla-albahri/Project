/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sportsmanagementstack;

import java.util.Iterator;
import java.util.Stack;

/**
 *
 * @author Elite
 */


    // كلاس الفريق (Team) باستخدام شجرة Tree
class Team extends SportEntity {
    private TreeNode<SportEntity> root; // الجذر هو المدرب

    public Team(String name, Coach coach) {
        super(name);
        this.root = new TreeNode<>(coach); // المدرب هو الجذر
    }

    public void addPlayer(Player player) {
        root.addChild(new TreeNode<>(player)); // إضافة اللاعبين كأبناء للمدرب
    }

    
    public boolean removePlayer(String playerName) {
        Iterator<TreeNode<SportEntity>> iterator = root.getChildren().iterator();

        while (iterator.hasNext()) {
            TreeNode<SportEntity> playerNode = iterator.next();
            if (playerNode.data.getName().equals(playerName)) {
                iterator.remove(); // حذف اللاعب من قائمة اللاعبين
                System.out.println("اللاعب '" + playerName + "' تم حذفه من الفريق " + getName());
                return true;
            }
        }

        System.out.println(" اللاعب '" + playerName + "' غير موجود في الفريق " + getName());
        return false; // لم يتم العثور على اللاعب
    }
    public Player searchPlayer(String playerName) {
        for (TreeNode<SportEntity> playerNode : root.getChildren()) {
            if (playerNode.data.getName().equals(playerName)) {
                return (Player) playerNode.data;
            }
        }
        return null; // اللاعب غير موجود
    }
    public boolean updatePlayer(String playerName, int newAge, String newPosition) {
        Player player = searchPlayer(playerName);

        if (player != null) {
            // إنشاء لاعب جديد بالقيم المعدلة
            Player updatedPlayer = new Player(playerName, newAge, newPosition);

            // حذف اللاعب القديم
            removePlayer(playerName);

            // إضافة اللاعب المعدل
            addPlayer(updatedPlayer);

            System.out.println("تم تعديل بيانات اللاعب '" + playerName + "'");
            return true;
        }

        System.out.println(" اللاعب '" + playerName + "' غير موجود");
        return false;
    }



    public TreeNode<SportEntity> getTeamHierarchy() {
        return root;
    }

    @Override
    public String getType() {
        return "Team";
    }

    @Override
    public String toString() {
        return "Team{name='" + getName() + "', coach=" + root.data + ", players=" + root.getChildren() + "}";
    }
}
