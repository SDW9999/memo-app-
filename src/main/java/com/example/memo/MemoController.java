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
    public String list(@RequestParam(required = false) String q, Model model) {
        if (q == null || q.isBlank()) {
            model.addAttribute("memos", memoRepository.findAllByOrderByIdDesc());
        } else {
            model.addAttribute("memos", memoRepository.findByContentContainingOrderByIdDesc(q));
        }
        model.addAttribute("q", q);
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
