package com.barisd._07_UserPcComponentProject;

import com.barisd._07_UserPcComponentProject.dto.ComponentTypeUsageDto;
import com.barisd._07_UserPcComponentProject.dto.UserPcCountDto;
import com.barisd._07_UserPcComponentProject.enums.EComponentType;
import com.barisd._07_UserPcComponentProject.repository.ComponentRepository;
import com.barisd._07_UserPcComponentProject.repository.PcRepository;
import com.barisd._07_UserPcComponentProject.repository.UserRepository;
import com.barisd._07_UserPcComponentProject.service.ComponentService;
import com.barisd._07_UserPcComponentProject.service.PcService;
import com.barisd._07_UserPcComponentProject.service.UserService;

import java.util.List;


public class Main {
    public static final UserRepository userRepository = new UserRepository();
    public static final PcRepository pcRepository = new PcRepository();
    public static final ComponentRepository componentRepository = new ComponentRepository();
    public static final UserService userService = new UserService(userRepository);
    public static final PcService pcService = new PcService(pcRepository);
    public static final ComponentService componentService = new ComponentService(componentRepository);


    public static void main(String[] args) {

        DataInitializer dataInitializer = new DataInitializer(userService, pcService, componentService);
        dataInitializer.initData();

        System.out.println("İsme göre arama: 'Anıl'");
        userRepository.findByName("Anıl")
                .forEach(u -> System.out.println(u.getName()));

        System.out.println("Adres filtresi: 'Istanbul'");
        userRepository.filterByAddress("istanbul")
                .forEach(u -> System.out.println(u.getName() + " - " + u.getAddress()));

        System.out.println("Yaş aralığı: 25 - 40");
        userRepository.filterByAgeRange(25, 40)
                .forEach(u -> System.out.println(u.getName() + " - Yaş: " + u.getAge()));
        // Belirli bir bileşene sahip kullanıcıları filtreleme
        System.out.println("GPU bileşenine sahip kullanıcılar:");
        userRepository.findUsersByComponentType(EComponentType.GPU)
                .forEach(user -> System.out.println("ID: " + user.getId() + ", İsim: " + user.getName()));

        System.out.println("Kullanıcıları bilgisayar sayısına göre sırala:");
        List<UserPcCountDto> pcCounts = userRepository.findAllUsersOrderByPcCountDesc();
        pcCounts.forEach(dto -> System.out.println(dto.userName() + " - PC Sayısı: " + dto.pcCount()));


        // userId ile PC'leri listeleyelim
        System.out.println("Anıl'ın PC'leri:");
        pcRepository.findByUserId(4L)
                .forEach(pc -> System.out.println(pc.getPcName()));

        // İsimle PC arama
        System.out.println("İsimle arama (içinde 'UBUNTU' geçen):");
        pcRepository.searchByPcName("UBUNTU")
                .forEach(pc -> System.out.println(pc.getPcName()));

        // GPU bileşenine sahip bilgisayarlar
        System.out.println("GPU bileşenine sahip bilgisayarlar:");
        pcRepository.findByComponentType(EComponentType.GPU)
                .forEach(pc -> System.out.println("PC ID: " + pc.getId() + " - PC Name: " + pc.getPcName()));


        // Kullanıcıya ait bilgisayar sayısı
        System.out.println("Anıl'ın bilgisayar sayısı: " + pcRepository.countByUserId(4L));

        System.out.println("=== COMPONENT TESTLERİ ===");

        // Bileşen adına göre arama
        System.out.println("Adında 'intel' geçen bileşenler:");
        componentRepository.searchByName("intel")
                .forEach(c -> System.out.println("ID: " + c.getId() + ", Ad: " + c.getName() + ", Tip: " + c.getType()));

        // Bileşen tipine göre filtreleme
        System.out.println("RAM bileşenleri:");
        componentRepository.filterByComponentType(EComponentType.RAM)
                .forEach(c -> System.out.println("ID: " + c.getId() + ", Ad: " + c.getName()));

        // Belirli bir PC'ye ait bileşenler
        System.out.println("PC ID 1'e ait bileşenler:");
        componentRepository.findByPcId(1L)
                .forEach(c -> System.out.println("Ad: " + c.getName() + ", Tip: " + c.getType()));

        //En çok kullanılan bileşen tipi
        ComponentTypeUsageDto mostUsed = componentRepository.getMostUsedComponentType();
        System.out.println("En çok kullanılan bileşen: " + mostUsed.type() + " (" + mostUsed.count() + " kez)");

    }
}