package com.example.memo;

import java.util.List;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api/memos")
public class MemoApiController {

    private final MemoRepository memoRepository;

    public MemoApiController(MemoRepository memoRepository) {
        this.memoRepository = memoRepository;
    }

    @GetMapping
    public List<Memo> list(@RequestParam(required = false) String q) {
        if (q == null || q.isBlank()) {
            return memoRepository.findAllByOrderByIdDesc();
        }
        return memoRepository.findByContentContainingOrderByIdDesc(q);
    }

    @PostMapping
    public ResponseEntity<Memo> create(@RequestBody Map<String, String> body) {
        String content = body.get("content");
        if (content == null || content.isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(memoRepository.save(new Memo(content)));
    }
}
