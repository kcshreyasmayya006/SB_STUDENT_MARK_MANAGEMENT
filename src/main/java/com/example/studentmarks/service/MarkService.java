
package com.example.studentmarks.service;

import com.example.studentmarks.entity.Mark;
import com.example.studentmarks.repository.MarkRepository;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MarkService {

    private final MarkRepository repository;

    public MarkService(MarkRepository repository) {
        this.repository = repository;
    }

    public List<Mark> getAll() {
        return repository.findAll();
    }

    public Mark getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new IllegalArgumentException("Record not found"));
    }

    public Mark create(Mark mark) {
        validate(mark);
        mark.setId(null);
        return repository.save(mark);
    }

    public Mark update(Long id, Mark mark) {

        Mark existing = getById(id);

        validate(mark);

        existing.setUsn(mark.getUsn());
        existing.setStudentName(mark.getStudentName());
        existing.setSubject(mark.getSubject());
        existing.setMarks(mark.getMarks());
        existing.setExamDate(mark.getExamDate());

        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.delete(getById(id));
    }

    public List<Mark> byThreshold(Integer minMarks) {

        if (minMarks == null || minMarks < 0 || minMarks > 100) {
            throw new IllegalArgumentException(
                "Marks must be between 0 and 100");
        }

        return repository.findByMarksGreaterThanEqual(minMarks);
    }

    public List<Mark> bySubject(String subject) {

        if (subject == null || subject.isBlank()) {
            throw new IllegalArgumentException("Subject is required");
        }

        return repository.findBySubjectIgnoreCase(subject.trim());
    }

    public List<Mark> top(int limit) {

        if (limit < 1 || limit > 100) {
            throw new IllegalArgumentException(
                "Limit must be between 1 and 100");
        }

        return repository.findAllByOrderByMarksDesc(
            PageRequest.of(0, limit));
    }

    private void validate(Mark mark) {

        if (mark.getUsn() == null || mark.getUsn().isBlank()) {
            throw new IllegalArgumentException("USN is required");
        }

        if (mark.getStudentName() == null ||
            !mark.getStudentName().matches("[a-zA-Z ]+")) {

            throw new IllegalArgumentException(
                "Student name must contain only letters and spaces");
        }

        if (mark.getSubject() == null ||
            mark.getSubject().isBlank()) {

            throw new IllegalArgumentException("Subject is required");
        }

        if (mark.getMarks() == null ||
            mark.getMarks() < 0 || mark.getMarks() > 100) {

            throw new IllegalArgumentException(
                "Marks must be between 0 and 100");
        }

        if (mark.getExamDate() == null) {
            throw new IllegalArgumentException(
                "Exam date is required");
        }

        mark.setUsn(mark.getUsn().trim().toUpperCase());
        mark.setStudentName(mark.getStudentName().trim());
        mark.setSubject(mark.getSubject().trim());
    }
}
