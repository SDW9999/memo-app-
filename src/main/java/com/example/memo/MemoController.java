package com.example.memo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MemoController {

    private final MemoRepository memoRepository;

    public MemoController(MemoRepository memoRepository) {
        this.memoRepository = memoRepository;
    }

    @GetMapping("/")
    public String list(Model model) {
        model.addAttribute("memos", memoRepository.findAllByOrderByIdDesc());
        return "index";
    }

    @PostMapping("/memos")
    public String create(@RequestParam String content) {
        if (!content.isBlank()) {
            memoRepository.save(new Memo(content));
        }
        return "redirect:/";
    }
}
