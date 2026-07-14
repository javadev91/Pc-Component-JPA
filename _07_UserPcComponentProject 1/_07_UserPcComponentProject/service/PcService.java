package com.barisd._07_UserPcComponentProject.service;

import com.barisd._07_UserPcComponentProject.entity.Pc;
import com.barisd._07_UserPcComponentProject.enums.EComponentType;
import com.barisd._07_UserPcComponentProject.repository.PcRepository;

import java.util.List;

public class PcService extends BaseService<Pc, Long> {

    private final PcRepository pcRepository;

    public PcService(PcRepository pcRepository) {
        super(pcRepository);
        this.pcRepository = pcRepository;
    }

    public List<Pc> findPcByUserId(Long userId) {
        return pcRepository.findByUserId(userId);
    }

    public List<Pc> searchPcByName(String pcName) {
        return pcRepository.searchByPcName(pcName);
    }

    public List<Pc> findPcByComponentType(EComponentType componentType) {
        return pcRepository.findByComponentType(componentType);
    }

    public Long countPcByUserId(Long userId) {
        return pcRepository.countByUserId(userId);
    }

}