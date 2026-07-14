package com.barisd._07_UserPcComponentProject.entity;

import com.barisd._07_UserPcComponentProject.enums.EComponentType;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity//@ToString, @EqualsAndHashCode, @Getter, @Setter, @RequiredArgsConstructor
@Table(name = "tbl_component")
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor

public class Component extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "pc_id")
    private Long pcId;

    @Column(name = "name")
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "type")
    private EComponentType type;
}
