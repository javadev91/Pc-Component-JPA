package com.barisd._07_UserPcComponentProject.Controller;

import com.barisd._07_UserPcComponentProject.DataInitializer;
import com.barisd._07_UserPcComponentProject.repository.ComponentRepository;
import com.barisd._07_UserPcComponentProject.repository.PcRepository;
import com.barisd._07_UserPcComponentProject.repository.UserRepository;
import com.barisd._07_UserPcComponentProject.service.ComponentService;
import com.barisd._07_UserPcComponentProject.service.PcService;
import com.barisd._07_UserPcComponentProject.service.UserService;

public class MainController extends BaseController {
    private UserRepository userRepository;
    private PcRepository pcRepository;
    private ComponentRepository componentRepository;

    private UserService userService;
    private PcService pcService;
    private ComponentService componentService;

    private UserController userController;
    private PcController pcController;
    private ComponentController componentController;

    public MainController() {
        this.userRepository = new UserRepository();
        this.pcRepository = new PcRepository();
        this.componentRepository = new ComponentRepository();

        this.userService = new UserService(userRepository);
        this.pcService = new PcService(pcRepository);
        this.componentService = new ComponentService(componentRepository);

        this.userController = new UserController(userService,pcService,componentService);
        this.pcController = new PcController(pcService, componentService, userService);
        this.componentController = new ComponentController(componentService, pcService);
    }

    public void run() {
        initializeTestData();
        while (true) {
            System.out.println("Ana Menü:");
            System.out.println("1. Kullanıcı İşlemleri");
            System.out.println("2. Bilgisayar İşlemleri");
            System.out.println("3. Bileşen İşlemleri");
            System.out.println("4. Sorgular ve Raporlar");
            System.out.println("5. Çıkış");

            int choice = readInt("Seçiminizi yapınız");

            switch (choice) {
                case 1:
                    userController.showUserMenu();
                    break;
                case 2:
                    pcController.showPcMenu();
                    break;
                case 3:
                    componentController.showComponentMenu();
                    break;
                case 4:
                    showQueriesMenu();
                    break;
                case 5:
                    System.out.println("Çıkılıyor...");
                    return;
                default:
                    System.out.println("Geçersiz seçim! Tekrar deneyin.");
                    break;
            }
        }
    }

    public void showQueriesMenu() {
        int choice;
        while (true) {
            System.out.println("Sorgular ve Raporlar:");
            System.out.println("1. Kullanıcının Bilgisayarlarını Listele");
            System.out.println("2. Kullanıcının Bilgisayar ve Bileşenlerini Listele");
            System.out.println("3. Tüm Kullanıcıların Bilgisayar ve Bileşenlerini Listele");
            System.out.println("4. Bileşen Arama (PC Listesi)");
            System.out.println("5. Bileşene Sahip Kullanıcıları Listele");
            System.out.println("6. En Çok Kullanılan Bileşen Raporu");
            System.out.println("7. Kullanıcı Bilgisayar Sayıları");
            System.out.println("8. Ana Menüye Dön");

            choice = readInt("Seçiminizi yapınız");

            switch (choice) {
                case 1:
                    pcController.searchPcByUser();
                    break;
                case 2:
                    userController.listUserPcsAndComponents();
                    break;
                case 3:
                    userController.listAllUsersWithPcsAndComponents();
                    break;
                case 4:
                    componentController.listPcsByComponent();
                    break;
                case 5:
                    userController.findUsersByComponent();
                    break;
                case 6:
                    componentController.showMostUsedComponentType();
                    break;
                case 7:
                    pcController.countPc();
                    break;
                case 8:
                    System.out.println("Ana Menüye Dönülüyor...");
                    return;
                default:
                    System.out.println("Geçersiz seçim! Tekrar deneyin.");
                    break;
            }
        }
    }

        public void initializeTestData () {
            DataInitializer dataInitializer = new DataInitializer(userService, pcService, componentService);
            dataInitializer.initData();
        }
    }
