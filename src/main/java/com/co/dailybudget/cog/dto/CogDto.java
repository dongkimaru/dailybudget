package com.co.dailybudget.cog.dto;

import com.co.dailybudget.cog.entity.Cog;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class CogDto {

    private int id;
    private Cog.CogType cogType;
    private String category;
    private int amount;
    private String memo;
    private String date;
    private LocalDateTime createDate;
    private LocalDateTime updateDate;
}
