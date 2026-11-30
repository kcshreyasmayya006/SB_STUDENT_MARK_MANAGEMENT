package com.example.studentmarks.service;

import com.example.studentmarks.entity.Mark;
import com.example.studentmarks.repository.MarkRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MarkService {
    private final MarkRepository repository;
    public MarkService(MarkRepository repository) { this.repository = repository; }

    public List<Mark> getAll() { return repository.findAll(); }
    public Mark getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Mark record not found with id: " + id));
    }
    public Mark create(Mark mark) { validate(mark); mark.setId(null); return repository.save(mark); }
    public Mark update(Long id, Mark mark) {
        Mark existing = getById(id);
        validate(mark);
        existing.setStudentName(mark.getStudentName().trim());
        existing.setSubject(mark.getSubject().trim());
        existing.setMarks(mark.getMarks());
        existing.setExamDate(mark.getExamDate());
        return repository.save(existing);
    }
    public void delete(Long id) { repository.delete(getById(id)); }
    public List<Mark> byThreshold(Integer minMarks) {
        if (minMarks == null || minMarks < 0 || minMarks > 100) throw new IllegalArgumentException("minMarks must be between 0 and 100");
        return repository.findByMarksGreaterThanEqual(minMarks);
    }
    public List<Mark> bySubject(String subject) {
        if (subject == null || subject.isBlank()) throw new IllegalArgumentException("Subject must not be blank");
        return repository.findBySubjectIgnoreCase(subject.trim());
    }
    public List<Mark> top(int limit) {
        if (limit < 1 || limit > 100) throw new IllegalArgumentException("limit must be between 1 and 100");
        return repository.findAllByOrderByMarksDesc(PageRequest.of(0, limit));
    }
    private void validate(Mark mark) {
        if (mark.getStudentName() == null || mark.getStudentName().isBlank()) throw new IllegalArgumentException("Student name must not be blank");
        if (mark.getSubject() == null || mark.getSubject().isBlank()) throw new IllegalArgumentException("Subject must not be blank");
        if (mark.getMarks() == null || mark.getMarks() < 0 || mark.getMarks() > 100) throw new IllegalArgumentException("Marks must be between 0 and 100");
        if (mark.getExamDate() == null) throw new IllegalArgumentException("Exam date is required");
        mark.setStudentName(mark.getStudentName().trim());
        mark.setSubject(mark.getSubject().trim());
    }
}
