/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sportsmanagementstack;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Elite
 */

   

class TreeNode<T> {  // <T> تعني أنه كلاس عام (Generic) يمكنه تخزين أي نوع بيانات
    T data;  // تخزين البيانات داخل العقدة
    List<TreeNode<T>> children;  // قائمة بالعقد الأبناء

    public TreeNode(T data) {  // مُنشئ الكلاس
        this.data = data;
        this.children = new ArrayList<>();  // تهيئة قائمة الأبناء كقائمة فارغة
    }

    public void addChild(TreeNode<T> child) {  // دالة لإضافة ابن للعقدة الحالية
        children.add(child);
    }

    public List<TreeNode<T>> getChildren() {  // دالة لاسترجاع قائمة الأبناء
        return children;
    }

    @Override
    public String toString() {  // دالة لعرض محتوى العقدة كـ `String`
        return data.toString();
    }
}


