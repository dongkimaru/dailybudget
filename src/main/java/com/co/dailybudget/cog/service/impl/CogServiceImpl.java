package com.co.dailybudget.cog.service.impl;

import com.co.dailybudget.DataNotFoundExcetpion;
import com.co.dailybudget.cog.dto.CogDto;
import com.co.dailybudget.cog.entity.Cog;
import com.co.dailybudget.cog.form.CogForm;
import com.co.dailybudget.cog.repository.CogRepository;
import com.co.dailybudget.cog.service.CogService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class CogServiceImpl implements CogService {

    private static final Logger logger = LoggerFactory.getLogger(CogServiceImpl.class);

    private final CogRepository cogRepository;

    @Override
    public List<CogDto> getCogList() {

        List<CogDto> result = new ArrayList<>();

        List<Cog> list = cogRepository.findAll();
        logger.info("DB에서 조회된 Cog 엔티티 개수: {}", list.size());

        list.forEach(e -> {
           result.add(CogDto.builder()
                   .id(e.getId())
                   .cogType(e.getType())
                   .category(e.getCategory())
                   .amount(e.getAmount())
                   .memo(e.getMemo())
                   .date(e.getDate())
                   .createDate(e.getCreateDate())
                   .updateDate(e.getUpdateDate())
                   .build());
        });

        return result;
    }

    @Override
    public CogDto getCogDetail(int cogId) {
        var optionalCog = cogRepository.findById(cogId);

        if(optionalCog.isEmpty()) {
            throw new DataNotFoundExcetpion("데이터가 존재하지 않습니다.");
        }

        Cog cog = optionalCog.get();

        List<CogDto> cogs = new ArrayList<>();
        if(cog.getCogList() != null) {
            cog.getCogList().forEach(e -> {
                cogs.add(CogDto.builder()
                    .id(e.getId())
                    .cogType(e.getType())
                    .category(e.getCategory())
                    .amount(e.getAmount())
                    .memo(e.getMemo())
                    .date(e.getDate())
                    .createDate(e.getCreateDate())
                    .build());
            });
        }
        return CogDto.builder()
                .id(cog.getId())
                .cogType(cog.getType())
                .category(cog.getCategory())
                .amount(cog.getAmount())
                .memo(cog.getMemo())
                .date(cog.getDate())
                .createDate(cog.getCreateDate())
                .updateDate(cog.getUpdateDate())
                .build();
    }

    @Override
    public void createCog(CogForm model) {
        cogRepository.save(Cog.builder()
                .type(model.getType())
                .category(model.getCategory())
                .amount(model.getAmount())
                .memo(model.getMemo())
                .date(model.getDate())
                .createDate(LocalDateTime.now())
                .build());
    }

    @Override
    public void update(int id, CogForm form) {

        var cog = cogRepository.findById(id)
                .orElseThrow(() -> new DataNotFoundExcetpion("데이터가 존재하지 않습니다."));

        cog.setType(form.getType());
        cog.setCategory(form.getCategory());
        cog.setAmount(form.getAmount());
        cog.setMemo(form.getMemo());
        cog.setUpdateDate(LocalDateTime.now());
        cogRepository.save(cog);
    }


    @Override
    public void deleteCog(int cogId) {

        var cog =  cogRepository.findById(cogId)
                .orElseThrow(() -> new DataNotFoundExcetpion("데이터가 존재하지 않습니다."));

        cogRepository.deleteById(cogId);
    }

}
