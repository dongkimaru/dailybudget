package com.co.dailybudget.cog.controller;

import com.co.dailybudget.cog.dto.CogDto;
import com.co.dailybudget.cog.form.CogForm;
import com.co.dailybudget.cog.service.CogService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@RequiredArgsConstructor
@Controller
public class CogController {

    private static final Logger logger = LoggerFactory.getLogger(CogController.class);

    private final CogService cogService;

    private CogDto getCog(int id) { return cogService.getCogDetail(id); }

    // 페이지 오픈요청 시 저장된 값 있을 시 바로 캘린더에 값을 등록해주기 위해 전체 조회
    @GetMapping("/dailyBudget")
    private String list(Model model) {
        var list = cogService.getCogList();
        model.addAttribute("cogs", list);

        return "dailyBudget";
    }

    // 등록
    @PostMapping("/cog/create")
    public String cogCreate( @Valid CogForm form, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("cogForm", form);
            return "dailyBudget";
        }

        cogService.createCog(form);

        return "redirect:/dailyBudget";
    }

    // 수정
    @PostMapping("/cog/{id}/update")
    public String update(@PathVariable int id, @Valid CogForm form, BindingResult bindingResult, Model model) {

        if(bindingResult.hasErrors()) {
            var cog = getCog(id);
            model.addAttribute("cog", cog);
        }

        cogService.update(id, form);

        return "redirect:/dailyBudget";
    }

    // 삭제
    @GetMapping("/cog/{id}/delete")
    public String delete(@PathVariable int id) {

        cogService.deleteCog(id);

        return "redirect:/dailyBudget";
    }

}
