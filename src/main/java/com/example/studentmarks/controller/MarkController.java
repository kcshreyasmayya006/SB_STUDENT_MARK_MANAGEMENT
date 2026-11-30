package com.example.studentmarks.controller;

import com.example.studentmarks.entity.Mark;
import com.example.studentmarks.service.MarkService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/marks")
@CrossOrigin
public class MarkController {
    private final MarkService service;
    public MarkController(MarkService service) { this.service = service; }

    @GetMapping public List<Mark> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public Mark getOne(@PathVariable Long id) { return service.getById(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public Mark create(@Valid @RequestBody Mark mark) { return service.create(mark); }
    @PutMapping("/{id}") public Mark update(@PathVariable Long id, @Valid @RequestBody Mark mark) { return service.update(id, mark); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id) { service.delete(id); }

    @GetMapping("/reports/threshold")
    public List<Mark> threshold(@RequestParam Integer minMarks) { return service.byThreshold(minMarks); }
    @GetMapping("/reports/subject")
    public List<Mark> subject(@RequestParam String subject) { return service.bySubject(subject); }
    @GetMapping("/reports/top")
    public List<Mark> top(@RequestParam(defaultValue = "5") int limit) { return service.top(limit); }
}
