package com.barisd._07_UserPcComponentProject.Controller;

import com.barisd._07_UserPcComponentProject.dto.UserPcCountDto;
import com.barisd._07_UserPcComponentProject.entity.Component;
import com.barisd._07_UserPcComponentProject.entity.Pc;
import com.barisd._07_UserPcComponentProject.entity.User;
import com.barisd._07_UserPcComponentProject.enums.EComponentType;
import com.barisd._07_UserPcComponentProject.service.ComponentService;
import com.barisd._07_UserPcComponentProject.service.PcService;
import com.barisd._07_UserPcComponentProject.service.UserService;

import java.util.List;
import java.util.Optional;

public class PcController extends BaseController {
    private final PcService pcService;
    private final ComponentService componentService;
    private final UserService userService;

    public PcController(PcService pcService, ComponentService componentService,  UserService userService) {
        this.pcService = pcService;
        this.componentService = componentService;
        this.userService = userService;
    }

    public void showPcMenu() {
        while (true) {
            System.out.println("\n=== Bilgisayar İşlemleri ===");
            System.out.println("1- Bilgisayar Ekle");
            System.out.println("2- Bilgisayar Listele");
            System.out.println("3- Kullanıcıya Bilgisayar Ata");
            System.out.println("4- Bilgisayar Güncelle");
            System.out.println("5- Bilgisayar Sil");
            System.out.println("6- Bilgisayara Bileşen Ekle");
            System.out.println("7- Bilgisayar Arama");
            System.out.println("0- Ana Menüye Dön");

            int choice = readInt("Seçiminiz:");

            switch (choice) {
                case 1:
                    addPc();
                    break;
                case 2:
                    listPcs();
                    break;
                case 3:
                    assignPcToUser();
                    break;
                case 4:
                    updatePc();
                    break;
                case 5:
                    deletePc();
                    break;
                case 6:
                    addComponentToPc();
                    break;
                case 7:
                    searchPcMenu();
                    break;
                case 0:
                    System.out.println("Ana menüye dönülüyor...");
                    return;
                default:
                    printErrorMessage("Geçersiz seçim! Lütfen geçerli bir seçim yapın.");
            }
        }
    }



    private void addPc() {
        String name = readString("Bilgisayar Adı:");
        long userId = readInt("Kullanıcı ID:");

        Pc pc = Pc.builder()
                .pcName(name)
                .userId(userId)
                .build();

        pcService.save(pc);
        System.out.println("Bilgisayar başarıyla eklendi!");
    }

    private void listPcs() {
        List<Pc> pcs = pcService.findAll();
        if (pcs.isEmpty()) {
            printErrorMessage("Kayıtlı bilgisayar bulunamadı.");
        } else {
            pcs.forEach(System.out::println);
        }
    }

    private void updatePc() {
        listPcs();
        long pcId = readInt("Güncellenecek Bilgisayar ID:");

        Optional<Pc> pcOptional = pcService.findById(pcId);
        if (pcOptional.isEmpty()) {
            printErrorMessage("Bilgisayar bulunamadı!");
            return;
        }

        Pc pc = pcOptional.get();

        String newName = readString("Yeni Bilgisayar Adı (" + pc.getPcName() + "):");

        if (!newName.isBlank()) pc.setPcName(newName);

        pc.setUpdateAt(System.currentTimeMillis());
        pcService.update(pc);
        System.out.println("Bilgisayar başarıyla güncellendi!");
    }

    private void deletePc() {
        listPcs();
        long pcId = readInt("Silinecek Bilgisayar ID:");

        Optional<Pc> pcOptional = pcService.findById(pcId);
        if (pcOptional.isEmpty()) {
            printErrorMessage("Bilgisayar bulunamadı!");
            return;
        }

        pcService.deleteById(pcId);
        System.out.println("Bilgisayar başarıyla silindi!");
    }

    private void addComponentToPc() {
        listPcs();
        long pcIdToAdd = readInt("Bileşen eklemek istediğiniz Bilgisayar ID:");
        Optional<Pc> pcOptional = pcService.findById(pcIdToAdd);

        if (pcOptional.isEmpty()) {
            printErrorMessage("Bilgisayar bulunamadı!");
            return;
        }

        System.out.println("Eklemek istediğiniz bileşen tipini seçin:");
        for (EComponentType type : EComponentType.values()) {
            System.out.println(type.ordinal() + ". " + type);
        }

        int componentTypeOrdinal = readInt("Bileşen tipi seçin:");
        if (componentTypeOrdinal < 0 || componentTypeOrdinal >= EComponentType.values().length) {
            printErrorMessage("Geçersiz bileşen tipi!");
            return;
        }

        EComponentType selectedType = EComponentType.values()[componentTypeOrdinal];
        List<Component> availableComponents = componentService.filterByComponentType(selectedType);

        if (availableComponents.isEmpty()) {
            printErrorMessage(selectedType + " tipinde kayıtlı bileşen bulunmamaktadır!");
            return;
        }
        System.out.println("\nEkleyebileceğiniz " + selectedType + " bileşenleri:");
        for (int i = 0; i < availableComponents.size(); i++) {
            System.out.println(i + ". " + availableComponents.get(i).getName() + " (ID: " + availableComponents.get(i).getId() + ")");
        }
        int selectedComponentIndex = readInt("Eklemek istediğiniz bileşen numarasını seçin:");
        if (selectedComponentIndex < 0 || selectedComponentIndex >= availableComponents.size()) {
            printErrorMessage("Geçersiz bileşen numarası!");
            return;
        }
        Component componentToAdd = availableComponents.get(selectedComponentIndex);

        Component newComponent = Component.builder()
                .pcId(pcIdToAdd)
                .name(componentToAdd.getName())
                .type(selectedType)
                .build();

        componentService.save(newComponent);

        System.out.println(newComponent.getName() + " bileşeni başarıyla eklendi.");
    }

    private void assignPcToUser() {
        listPcs();
        long pcId = readInt("Bilgisayar ID:");
        Optional<Pc> pcOptional = pcService.findById(pcId);

        if (pcOptional.isEmpty()) {
            printErrorMessage("Bilgisayar bulunamadı!");
            return;
        }
        Pc pc = pcOptional.get();

        listUsers();
        long userId = readInt("Kullanıcı ID:");

        pc.setUserId(userId);
        pc.setUpdateAt(System.currentTimeMillis());  // Update the timestamp

        pcService.update(pc);
        System.out.println("Bilgisayar başarıyla kullanıcıya atandı!");
    }

    private void searchPcMenu() {
        while (true) {
            System.out.println("\n=== Bilgisayar Arama ===");
            System.out.println("1- İsme Göre Ara");
            System.out.println("2- Kullanıcıya Göre Ara");
            System.out.println("3- Bileşen Tipine Göre Ara");
            System.out.println("0- Geri Dön");

            int choice = readInt("Seçiminiz:");

            switch (choice) {
                case 1:
                    searchPcByName();
                    break;
                case 2:
                    searchPcByUser();
                    break;
                case 3:
                    searchPcByComponentType();
                    break;
                case 0:
                    return;
                default:
                    printErrorMessage("Geçersiz seçim! Lütfen geçerli bir seçim yapın.");
            }
        }
    }

    private void searchPcByName() {
        String pcName = readString("Aranacak Bilgisayar Adı:");
        List<Pc> pcs = pcService.searchPcByName(pcName);
        if (pcs.isEmpty()) {
            printErrorMessage("Bilgisayar bulunamadı.");
        } else {
            pcs.forEach(System.out::println);
        }
    }

    public void searchPcByUser() {
        listUsers();
        long userId = readInt("Aranacak Kullanıcı ID:");
        List<Pc> pcs = pcService.findPcByUserId(userId);
        if (pcs.isEmpty()) {
            printErrorMessage("Bu kullanıcıya ait bilgisayar bulunamadı.");
        } else {
            pcs.forEach(System.out::println);
        }
    }

    private void searchPcByComponentType() {
        System.out.println("Bileşen tiplerini seçin:");
        for (EComponentType type : EComponentType.values()) {
            System.out.println(type.ordinal() + ". " + type);
        }
        int componentTypeOrdinal = readInt("Bileşen tipi seçin:");
        if (componentTypeOrdinal < 0 || componentTypeOrdinal >= EComponentType.values().length) {
            printErrorMessage("Geçersiz bileşen tipi!");
            return;
        }
        EComponentType selectedType = EComponentType.values()[componentTypeOrdinal];

        List<Pc> pcs = pcService.findPcByComponentType(selectedType);
        if (pcs.isEmpty()) {
            printErrorMessage(selectedType + " tipine sahip bilgisayar bulunamadı.");
        } else {
            System.out.println("\n" + selectedType + " tipine sahip bilgisayarlar:");
            pcs.forEach(System.out::println);
        }
    }

    public void countPc() {
        System.out.println("Kullanıcıları bilgisayar sayısına göre sırala:");
        List<UserPcCountDto> pcCounts = userService.findAllUsersOrderByPcCountDesc();
        pcCounts.forEach(dto -> System.out.println(dto.userName() + " - PC Sayısı: " + dto.pcCount()));
    }

    private void listUsers() {
        List<User> users = userService.findAll();
        if (users.isEmpty()) {
            printErrorMessage("Kayıtlı kullanıcı bulunamadı.");
        } else {
            users.forEach(System.out::println);
        }
    }
}