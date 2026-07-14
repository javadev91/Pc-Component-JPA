package com.barisd._07_UserPcComponentProject;

import com.barisd._07_UserPcComponentProject.entity.User;
import com.barisd._07_UserPcComponentProject.entity.Pc;
import com.barisd._07_UserPcComponentProject.entity.Component;
import com.barisd._07_UserPcComponentProject.enums.EComponentType;
import com.barisd._07_UserPcComponentProject.service.UserService;
import com.barisd._07_UserPcComponentProject.service.PcService;
import com.barisd._07_UserPcComponentProject.service.ComponentService;

public class DataInitializer {

    private final UserService userService;
    private final PcService pcService;
    private final ComponentService componentService;

    public DataInitializer(UserService userService, PcService pcService, ComponentService componentService) {
        this.userService = userService;
        this.pcService = pcService;
        this.componentService = componentService;
    }

    public void initData() {
        User user1 = User.builder()
                .name("Ali Veli")
                .address("Istanbul")
                .phone("5551112233")
                .age(28)
                .build();

        User user2 = User.builder()
                .name("Ayşe Yılmaz")
                .address("Ankara")
                .phone("5552223344")
                .age(35)
                .build();

        User user3 = User.builder()
                .name("Veli Demir")
                .address("İzmir")
                .phone("5553334455")
                .age(22)
                .build();
        User user4 = User.builder()
                .name("Anıl Özoğluöz")
                .address("Istanbul")
                .phone("5553334455")
                .age(22)
                .build();
        userService.save(user1);
        userService.save(user2);
        userService.save(user3);
        userService.save(user4);

        Pc pc1 = Pc.builder()
                .pcName("Ali'nin Oyuncu PC'si")
                .userId(user1.getId())
                .build();

        Pc pc2 = Pc.builder()
                .pcName("Ali'nin Ofis PC'si")
                .userId(user1.getId())
                .build();

        Pc pc3 = Pc.builder()
                .pcName("Ayşe'nin Laptop'u")
                .userId(user2.getId())
                .build();
        Pc pc4 = Pc.builder()
                .pcName("Anıl'ın UBUNTU Laptop'u")
                .userId(user4.getId())
                .build();

        Pc pc5 = Pc.builder()
                .pcName("Anıl'ın WINDOWS Laptop'u")
                .userId(user4.getId())
                .build();
        pcService.save(pc1);
        pcService.save(pc2);
        pcService.save(pc3);
        pcService.save(pc4);
        pcService.save(pc5);


        Component component1 = Component.builder()
                .pcId(1L)
                .name("Intel Core i7 12700K")
                .type(EComponentType.CPU)
                .build();

        Component component2 = Component.builder()
                .pcId(2L)
                .name("Corsair Vengeance 16GB")
                .type(EComponentType.RAM)
                .build();

        Component component3 = Component.builder()
                .pcId(3L)
                .name("ASUS ROG STRIX B550-F")
                .type(EComponentType.MAINBOARD)
                .build();

        Component component4 = Component.builder()
                .pcId(4L)
                .name("NVIDIA GTX 1650")
                .type(EComponentType.GPU)
                .build();

        Component component5 = Component.builder()
                .pcId(5L)
                .name("Samsung 970 EVO 1TB")
                .type(EComponentType.STORAGE)
                .build();

        Component component6 = Component.builder()
                .pcId(1L)
                .name("NVIDIA RTX 3060 Ti")
                .type(EComponentType.GPU)
                .build();

        componentService.save(component1);
        componentService.save(component2);
        componentService.save(component3);
        componentService.save(component4);
        componentService.save(component5);
        componentService.save(component6);
    }
}
