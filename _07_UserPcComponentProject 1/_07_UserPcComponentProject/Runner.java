package com.barisd._07_UserPcComponentProject;

import com.barisd._07_UserPcComponentProject.Controller.MainController;
import com.barisd._07_UserPcComponentProject.utility.JpaUtility;

public class Runner {
    public static void main(String[] args) {
        MainController mainController = new MainController();
        try {
            mainController.run();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            JpaUtility.closeEntityManagerFactory();
            System.out.println("Program sonlandı.");
        }
    }
}
