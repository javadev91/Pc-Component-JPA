package com.barisd._07_UserPcComponentProject.service;

import com.barisd._07_UserPcComponentProject.dto.ComponentTypeUsageDto;
import com.barisd._07_UserPcComponentProject.entity.Component;
import com.barisd._07_UserPcComponentProject.enums.EComponentType;
import com.barisd._07_UserPcComponentProject.repository.ComponentRepository;

import java.util.List;

public class ComponentService extends BaseService<Component, Long>{

    private final ComponentRepository componentRepository;

    public ComponentService(ComponentRepository componentRepository) {
        super(componentRepository);
        this.componentRepository = componentRepository;
    }

    public List<Component> filterByComponentType(EComponentType componentType) {
        return componentRepository.filterByComponentType(componentType);
    }

    public List<Component> findComponentsByPcId(Long pcId) {
        return componentRepository.findByPcId(pcId);
    }

    public List<Component> searchComponentByName(String name) {
        return componentRepository.searchByName(name);
    }

    public ComponentTypeUsageDto getMostUsedComponentType() {
        return componentRepository.getMostUsedComponentType();
    }

    public long getComponentCountForPc(long pcId) {
        return componentRepository.countComponentsByPcId(pcId);
    }

    public List<ComponentTypeUsageDto> getComponentTypeDistribution() {
        return componentRepository.getComponentTypeDistribution();
    }
}
