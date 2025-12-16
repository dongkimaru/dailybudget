package com.co.dailybudget.cog.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Getter
@Setter
@Entity
public class Cog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // 수입 / 지출
    @Enumerated(EnumType.STRING)
    @Column(length = 20, nullable = false)
    private CogType type;

    // 수입내역 / 지출내역 (항목)
    @Column(length = 100, nullable = false)
    private String category;

    // 금액
    private int amount;

    // 비고
    @Column(columnDefinition = "TEXT")
    private String memo;

    private String date;
    private LocalDateTime createDate;
    private LocalDateTime updateDate;

    @Transient
    private List<Cog> cogList;

    public enum CogType {
        IN,
        OUT
    }

}
