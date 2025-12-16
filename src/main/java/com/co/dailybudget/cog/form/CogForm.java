package com.co.dailybudget.cog.form;

import com.co.dailybudget.cog.entity.Cog;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;

@ToString
@Getter
@Setter
public class CogForm {

    private int cogId;

    @NotNull(message = "수입/지출 구분은 필수입니다.")
    private Cog.CogType type;

    // 항목
    @NotBlank(message = "항목을 입력하세요.")
    private String category;

    // 금액
    @Min(value = 1, message = "금액은 1원 이상이어야 합니다.")
    private int amount;

    // 비고
    private String memo;
    private String date;
}
