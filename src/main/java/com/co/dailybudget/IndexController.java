package com.co.dailybudget;

import com.co.dailybudget.cog.service.CogService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@RequiredArgsConstructor
@Controller
public class IndexController {

    private final CogService cogService;


    @GetMapping("/")
    public String index(Model model) {
        var list = cogService.getCogList();
        model.addAttribute("cogs", list);
        return "index";
    }


}
