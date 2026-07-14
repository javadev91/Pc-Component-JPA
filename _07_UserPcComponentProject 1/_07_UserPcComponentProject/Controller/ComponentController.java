package com.barisd._07_UserPcComponentProject.Controller;

import com.barisd._07_UserPcComponentProject.dto.ComponentTypeUsageDto;
import com.barisd._07_UserPcComponentProject.entity.Component;
import com.barisd._07_UserPcComponentProject.entity.Pc;
import com.barisd._07_UserPcComponentProject.enums.EComponentType;
import com.barisd._07_UserPcComponentProject.service.ComponentService;
import com.barisd._07_UserPcComponentProject.service.PcService;
import java.util.List;
import java.util.Optional;

public class ComponentController extends BaseController {
    private final ComponentService componentService;
    private final PcService pcService;

    public ComponentController(ComponentService componentService, PcService pcService) {
        this.componentService = componentService;
        this.pcService = pcService;
    }

    public void showComponentMenu() {
        while (true) {
            System.out.println("\n=== Bileşen İşlemleri ===");
            System.out.println("1- Bileşen Listele");
            System.out.println("2- Bileşen Ekle");
            System.out.println("3- Bileşen Güncelle");
            System.out.println("4- Bileşen Sil");
            System.out.println("5- Bileşen Arama");
            System.out.println("6- Bileşen Raporları");
            System.out.println("0- Ana Menüye Dön");

            int choice = readInt("Seçiminiz:");

            switch (choice) {
                case 1:
                    listComponents();
                    break;
                case 2:
                    addComponent();
                    break;
                case 3:
                    updateComponent();
                    break;
                case 4:
                    deleteComponent();
                    break;
                case 5:
                    searchComponentMenu();
                    break;
                case 6:
                    showReportsMenu();
                    break;
                case 0:
                    System.out.println("Ana menüye dönülüyor...");
                    return;
                default:
                    printErrorMessage("Geçersiz seçim! Lütfen geçerli bir seçim yapın.");
            }
        }
    }

    private void listComponents() {
        List<Component> components = componentService.findAll();
        if (components.isEmpty()) {
            printErrorMessage("Kayıtlı bileşen bulunamadı.");
        } else {
            components.forEach(System.out::println);
        }
    }

    private void addComponent() {
        String name = readString("Bileşen Adı:");
        EComponentType[] componentTypes = EComponentType.values();
        System.out.println("Bileşen Tipleri:");
        for (int i = 0; i < componentTypes.length; i++) {
            System.out.println((i + 1) + "- " + componentTypes[i]);
        }
        int typeChoice;
        EComponentType componentType;
        do {
            typeChoice = readInt("Bileşen Tipi Seçiniz:");
            if (typeChoice > 0 && typeChoice <= componentTypes.length) {
                componentType = componentTypes[typeChoice - 1];
                break;
            } else {
                printErrorMessage("Geçersiz bileşen tipi seçimi.");
            }
        } while (true);

        listPcs();
        long pcId = readInt("Hangi PC'ye eklenecek (ID):");

        Component component = Component.builder()
                .pcId(pcId)
                .name(name)
                .type(componentType)
                .build();
        componentService.save(component);
        System.out.println("Bileşen başarıyla eklendi!");
    }

    private void updateComponent() {
        listComponents();
        long id = readInt("Güncellenecek Bileşen ID:");
        Optional<Component> componentOptional = componentService.findById(id);

        if (componentOptional.isEmpty()) {
            printErrorMessage("Bileşen bulunamadı!");
            return;
        }

        Component component = componentOptional.get();

        String newName = readString("Yeni İsim (" + component.getName() + "):");
        System.out.println("Mevcut Bileşen Tipi: " + component.getType());
        EComponentType[] componentTypes = EComponentType.values();
        System.out.println("Yeni Bileşen Tipi Seçiniz:");
        for (int i = 0; i < componentTypes.length; i++) {
            System.out.println((i + 1) + "- " + componentTypes[i]);
        }
        int typeChoice;
        EComponentType newComponentType = component.getType();
        String typeInput = readString("Yeni Tip (Enter için aynı bırakın):");
        if (!typeInput.isEmpty()) {
            try {
                typeChoice = Integer.parseInt(typeInput);
                if (typeChoice > 0 && typeChoice <= componentTypes.length) {
                    newComponentType = componentTypes[typeChoice - 1];
                } else {
                    printErrorMessage("Geçersiz bileşen tipi seçimi. Eski tip korunuyor.");
                }
            } catch (NumberFormatException e) {
                printErrorMessage("Geçersiz tip formatı. Eski tip korunuyor.");
            }
        }

        System.out.println("Mevcut PC ID: " + component.getPcId());
        listPcs();
        String pcIdInput = readString("Yeni PC ID (Enter için aynı bırakın):");
        Long newPcId = component.getPcId();
        if (!pcIdInput.isEmpty()) {
            try {
                newPcId = Long.parseLong(pcIdInput);
            } catch (NumberFormatException e) {
                printErrorMessage("Geçersiz PC ID formatı. Eski PC korunuyor.");
            }
        }


        if (!newName.isBlank()) component.setName(newName);
        component.setType(newComponentType);
        component.setPcId(newPcId);
        component.setUpdateAt(System.currentTimeMillis());

        componentService.update(component);
        System.out.println("Bileşen başarıyla güncellendi!");
    }

    private void deleteComponent() {
        listComponents();
        long id = readInt("Silinecek Bileşen ID:");
        Optional<Component> componentOptional = componentService.findById(id);

        if (componentOptional.isEmpty()) {
            printErrorMessage("Bileşen bulunamadı!");
            return;
        }
        componentService.deleteById(id);
        System.out.println("Bileşen başarıyla silindi!");
    }

    private void searchComponentMenu() {
        while (true) {
            System.out.println("\n=== Bileşen Ara ===");
            System.out.println("1- İsme Göre Ara");
            System.out.println("2- Tipe Göre Ara");
            System.out.println("3- PC'ye Göre Ara");
            System.out.println("0- Geri Dön");

            int choice = readInt("Seçiminiz:");

            switch (choice) {
                case 1:
                    searchByName();
                    break;
                case 2:
                    searchByType();
                    break;
                case 3:
                    searchByPc();
                    break;
                case 0:
                    return;
                default:
                    printErrorMessage("Geçersiz seçim! Lütfen geçerli bir seçim yapın.");
            }
        }
    }

    private void searchByName() {
        String name = readString("Aranacak Bileşen Adı:");
        List<Component> components = componentService.searchComponentByName(name);
        if (components.isEmpty()) {
            printErrorMessage("Bileşen bulunamadı.");
        } else {
            components.forEach(System.out::println);
        }
    }

    private void searchByType() {
        EComponentType[] componentTypes = EComponentType.values();
        System.out.println("Arama Yapılacak Bileşen Tipi:");
        for (int i = 0; i < componentTypes.length; i++) {
            System.out.println((i + 1) + "- " + componentTypes[i]);
        }
        int typeChoice;
        EComponentType componentType;
        do {
            typeChoice = readInt("Bileşen Tipi Seçiniz:");
            if (typeChoice > 0 && typeChoice <= componentTypes.length) {
                componentType = componentTypes[typeChoice - 1];
                break;
            } else {
                printErrorMessage("Geçersiz bileşen tipi seçimi.");
            }
        } while (true);
        List<Component> components = componentService.filterByComponentType(componentType);
        if (components.isEmpty()) {
            printErrorMessage("Bu tipte bileşen bulunamadı.");
        } else {
            components.forEach(System.out::println);
        }
    }

    private void searchByPc() {
        listPcs();
        Long pcId = (long) readInt("Bileşenlerini listelemek istediğiniz PC ID:");
        List<Component> components = componentService.findComponentsByPcId(pcId);
        if (components.isEmpty()) {
            printErrorMessage("Bu PC'ye ait bileşen bulunamadı.");
        } else {
            components.forEach(System.out::println);
        }
    }

    private void showReportsMenu() {
        while (true) {
            System.out.println("\n=== Bileşen Raporları ===");
            System.out.println("1- Bileşene Sahip PC'leri Listele");
            System.out.println("2- En Çok Kullanılan Bileşen Tipi");
            System.out.println("3- PC Başına Ortalama Bileşen Sayısı");
            System.out.println("4- Bileşen Tipi Dağılımı");
            System.out.println("0- Önceki Menüye Dön");

            int choice = readInt("Seçiminiz:");

            switch (choice) {
                case 1:
                    listPcsByComponent();
                    break;
                case 2:
                    showMostUsedComponentType();
                    break;
                case 3:
                    showAverageComponentsPerPc();
                    break;
                case 4:
                    showComponentDistribution();
                    break;
                case 0:
                    return;
                default:
                    printErrorMessage("Geçersiz seçim! Lütfen geçerli bir seçim yapın.");
            }
        }
    }

    public void listPcsByComponent() {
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
        List<Pc> pcs = pcService.findPcByComponentType(selectedType);

        if (pcs.isEmpty()) {
            printErrorMessage("Seçtiğiniz bileşen tipine sahip bilgisayar bulunamadı.");
        } else {
            System.out.println("=== '" + selectedType.name() + "' Tipine Sahip PC'ler ===");
            for (Pc pc : pcs) {
                System.out.println("PC ID: " + pc.getId() + " | PC Adı: " + pc.getPcName());
            }
        }
    }

    public void showMostUsedComponentType() {
        ComponentTypeUsageDto mostUsedType = componentService.getMostUsedComponentType();
        if (mostUsedType != null) {
            System.out.println("En Çok Kullanılan Bileşen Tipi: " + mostUsedType.type() + " (" + mostUsedType.count() + " adet)");
        } else {
            printErrorMessage("Henüz hiç bileşen eklenmedi.");
        }
    }

    private void showAverageComponentsPerPc() {
        List<Pc> pcs = pcService.findAll();

        if (pcs.isEmpty()) {
            printErrorMessage("Hiç bilgisayar bulunamadı.");
            return;
        }

        long totalComponents = 0;
        for (Pc pc : pcs) {
            long componentCount = componentService.getComponentCountForPc(pc.getId());
            totalComponents += componentCount;
        }
        double average = (double) totalComponents / pcs.size();
        System.out.println("Ortalama Bileşen Sayısı (Bilgisayar Başına): " + average);
    }


    public void showComponentDistribution() {
        List<ComponentTypeUsageDto> distribution = componentService.getComponentTypeDistribution();

        for (ComponentTypeUsageDto dto : distribution) {
            System.out.println("Component Type: " + dto.type() + ", Usage Count: " + dto.count());
        }
    }

    private void listPcs() {
        List<Pc> pcs = pcService.findAll();
        if (pcs.isEmpty()) {
            printErrorMessage("Kayıtlı PC bulunamadı.");
        } else {
            System.out.println("\n=== Kayıtlı PC'ler ===");
            pcs.forEach(pc -> System.out.println(pc.getId() + "- " + pc.getPcName()));
        }
    }
}