package com.co.dailybudget.cog.service;

import com.co.dailybudget.cog.dto.CogDto;
import com.co.dailybudget.cog.form.CogForm;
import jakarta.validation.Valid;

import java.util.List;

public interface CogService {

    List<CogDto> getCogList();

    CogDto getCogDetail(int cogId);

    void createCog(CogForm model);

    void update(int id, @Valid CogForm form);

    void deleteCog(int cogId);
}
