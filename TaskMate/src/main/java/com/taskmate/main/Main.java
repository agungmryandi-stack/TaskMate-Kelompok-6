package com.taskmate.main;

import com.taskmate.view.DashboardForm;

public class Main {

    public static void main(String[] args) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new DashboardForm().setVisible(true);
            }
        });

    }

}