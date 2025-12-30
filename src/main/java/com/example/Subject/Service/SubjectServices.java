package com.example.Subject.Service;

import com.example.Subject.Model.Subject;
import com.example.Subject.Repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SubjectServices {

    @Autowired
    private SubjectRepository subjectRepository;

    // CREATE
    public Subject saveEntry(Subject subject) {
        return subjectRepository.save(subject);
    }

    // READ ALL
    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }

    // READ BY ID
    public Optional<Subject> getSubjectById(Long id) {
        return subjectRepository.findById(id);
    }

    // UPDATE (PARTIAL UPDATE)
    public Subject updateSubject(Long id, Subject newSubject) {

        Optional<Subject> optional = subjectRepository.findById(id);

        if (optional.isPresent()) {
            Subject old = optional.get();

            if (newSubject.getName() != null && !newSubject.getName().equals(" ")) {
                old.setName(newSubject.getName());
            }

            if (newSubject.getCredits() > 0) {
                old.setCredits(newSubject.getCredits());
            }

            return subjectRepository.save(old);
        } else {
            throw new RuntimeException("Subject not found with ID " + id);
        }
    }

    // DELETE
    public void deleteSubject(Long id) {

        Optional<Subject> optional = subjectRepository.findById(id);

        if (optional.isPresent()) {
            subjectRepository.deleteById(id);
        } else {
            throw new RuntimeException("Subject not found with ID " + id);
        }
    }
}
