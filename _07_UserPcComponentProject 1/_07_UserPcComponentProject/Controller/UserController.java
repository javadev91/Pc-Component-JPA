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

public class UserController extends BaseController {
    private final UserService userService;
    private final PcService pcService;
    private final ComponentService componentService;
    public UserController(UserService userService, PcService pcService, ComponentService componentService) {
        this.userService = userService;
        this.pcService = pcService;
        this.componentService = componentService;
    }

    public void showUserMenu() {
        while (true) {
            System.out.println("\n=== Kullanıcı İşlemleri ===");
            System.out.println("1- Kullanıcı Ekle");
            System.out.println("2- Kullanıcı Listele");
            System.out.println("3- Kullanıcı Ara");
            System.out.println("4- Kullanıcı Güncelle");
            System.out.println("5- Kullanıcı Sil");
            System.out.println("0- Ana Menüye Dön");

            int choice = readInt("Seçiminiz:");

            switch (choice) {
                case 1:
                    addUser();
                    break;
                case 2:
                    listUsers();
                    break;
                case 3:
                    searchUserMenu();
                    break;
                case 4:
                    updateUser();
                    break;
                case 5:
                    deleteUser();
                    break;
                case 0:
                    System.out.println("Ana menüye dönülüyor...");
                    return;
                default:
                    printErrorMessage("Geçersiz seçim! Lütfen geçerli bir seçim yapın.");
            }
        }
    }

    private void addUser() {
        String name = readString("Kullanıcı Adı:");
        String address = readString("Adres:");
        String phone = readString("Telefon:");
        int age = readInt("Yaş:");
        User user = User.builder()
                .name(name)
                .address(address)
                .phone(phone)
                .age(age)
                .build();
        userService.save(user);
        System.out.println("Kullanıcı başarıyla eklendi!");
    }

    private void listUsers() {
        List<User> users = userService.findAll();
        if (users.isEmpty()) {
            printErrorMessage("Kayıtlı kullanıcı bulunamadı.");
        } else {
            users.forEach(System.out::println);
        }
    }

    private void updateUser() {
        listUsers();
        long id = readInt("Güncellenecek Kullanıcı ID:");
        Optional<User> userOptional = userService.findById(id);

        if (userOptional.isEmpty()) {
            printErrorMessage("Kullanıcı bulunamadı!");
            return;
        }

        User user = userOptional.get();

        String newName = readString("Yeni İsim (" + user.getName() + "):");
        String newAddress = readString("Yeni Adres (" + user.getAddress() + "):");
        String newPhone = readString("Yeni Telefon (" + user.getPhone() + "):");
        String ageInput = readString("Yeni Yaş (" + user.getAge() + "):");

        if (!newName.isBlank()) user.setName(newName);
        if (!newAddress.isBlank()) user.setAddress(newAddress);
        if (!newPhone.isBlank()) user.setPhone(newPhone);
        if (!ageInput.isBlank()) {
            try {
                int newAge = Integer.parseInt(ageInput);
                user.setAge(newAge);
            } catch (NumberFormatException e) {
                printErrorMessage("Yaş bilgisi geçersiz! Eski yaş korunuyor.");
            }
        }

        user.setUpdateAt(System.currentTimeMillis());

        userService.update(user);
        System.out.println("Kullanıcı başarıyla güncellendi!");
    }

    private void deleteUser() {
        listUsers();
        long id = readInt("Silinecek Kullanıcı ID:");
        Optional<User> userOptional = userService.findById(id);

        if (userOptional.isEmpty()) {
            printErrorMessage("Kullanıcı bulunamadı!");
            return;
        }
        userService.deleteById(id);
        System.out.println("Kullanıcı başarıyla silindi!");
    }

    private void searchUserMenu() {
        while (true) {
            System.out.println("\n=== Kullanıcı Ara ===");
            System.out.println("1- İsme Göre Ara");
            System.out.println("2- Adrese Göre Ara");
            System.out.println("3- Yaş Aralığına Göre Ara");
            System.out.println("4- Bilgisayar Sayısına Göre Listele");
            System.out.println("0- Geri Dön");

            int choice = readInt("Seçiminiz:");

            switch (choice) {
                case 1:
                    searchUserByName();
                    break;
                case 2:
                    searchUserByAddress();
                    break;
                case 3:
                    searchUserByAge();
                    break;
                case 4:
                    searchUserByPcCount();
                    break;
                case 0:
                    return;
                default:
                    printErrorMessage("Geçersiz seçim! Lütfen geçerli bir seçim yapın.");
            }
        }
    }

    private void searchUserByName() {
        String name = readString("Aranacak Kullanıcı Adı:");
        List<User> users = userService.findUsersByName(name);
        if (users.isEmpty()) {
            printErrorMessage("Kullanıcı bulunamadı.");
        } else {
            users.forEach(System.out::println);
        }
    }

    private void searchUserByAddress() {
        String address = readString("Aranacak Adres:");
        List<User> users = userService.filterUsersByAddress(address);
        if (users.isEmpty()) {
            printErrorMessage("Adresine göre kullanıcı bulunamadı.");
        } else {
            users.forEach(System.out::println);
        }
    }

    private void searchUserByAge() {
        int minAge = readInt("Minimum Yaş:");
        int maxAge = readInt("Maksimum Yaş:");
        List<User> users = userService.filterUsersByAgeRange(minAge, maxAge);
        if (users.isEmpty()) {
            printErrorMessage("Belirtilen yaş aralığında kullanıcı bulunamadı.");
        } else {
            users.forEach(System.out::println);
        }
    }

    private void searchUserByPcCount() {
        List<UserPcCountDto> users = userService.getUsersOrderedByPcCount();
        if (users.isEmpty()) {
            printErrorMessage("Bilgisayar sayısına göre sıralanmış kullanıcı bulunamadı.");
        } else {
            users.forEach(System.out::println);
        }
    }

    public void listUserPcsAndComponents() {
        listUsers();
        long userId = readInt("PC'leri ve bileşenlerini görüntülemek istediğiniz Kullanıcı ID:");
        System.out.println();
        List<Pc> pcs = pcService.findPcByUserId(userId);

        if (pcs.isEmpty()) {
            printErrorMessage("Bu kullanıcıya ait bilgisayar bulunamadı.");
        } else {
            for (Pc pc : pcs) {
                System.out.println(pc);
                System.out.println(componentService.findComponentsByPcId(pc.getId()));
            }
        }
    }

    public void listAllUsersWithPcsAndComponents() {
        List<User> users = userService.findAll();

        if (users.isEmpty()) {
            printErrorMessage("Hiç kullanıcı bulunamadı.");
        } else {
            for (User user : users) {
                System.out.println("Kullanıcı ID: " + user.getId());
                System.out.println("Kullanıcı Adı: " + user.getName());

                List<Pc> pcs = pcService.findPcByUserId(user.getId());
                if (pcs.isEmpty()) {
                    System.out.println("Bu kullanıcıya ait bilgisayar bulunmamaktadır.");
                } else {
                    for (Pc pc : pcs) {
                        System.out.println("Bilgisayar ID: " + pc.getId());
                        System.out.println("Bilgisayar Bilgileri: " + pc);
                        List<Component> components = componentService.findComponentsByPcId(pc.getId());
                        if (components.isEmpty()) {
                            System.out.println("Bu bilgisayarın bileşeni bulunmamaktadır.");
                        } else {
                            components.forEach(component -> System.out.println("Bileşen: " + component));
                        }
                    }
                }
            }
        }
    }

    public void findUsersByComponent() {
        System.out.println("Listelemek istediğiniz bileşen tipini seçin:");
        for (EComponentType type : EComponentType.values()) {
            System.out.println(type.ordinal() + 1 + "- " + type.name());
        }
        int choice = readInt("Seçiminiz: ");
        if (choice < 1 || choice > EComponentType.values().length) {
            printErrorMessage("Geçersiz seçim yaptınız.");
            return;
        }

        EComponentType selectedType = EComponentType.values()[choice - 1];
        userService.findUsersByComponentType(selectedType)
                .forEach(user -> System.out.println("ID: " + user.getId() + ", İsim: " + user.getName()));
    }
}
