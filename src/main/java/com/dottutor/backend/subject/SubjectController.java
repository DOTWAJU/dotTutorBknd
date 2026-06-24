package com.dottutor.backend.subject;

import com.dottutor.backend.tutor.TutorProfile;
import com.dottutor.backend.tutor.TutorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/subjects")
@RequiredArgsConstructor
public class SubjectController {

    private final SubjectRepository subjectRepository;
    private final TutorRepository tutorRepository;

    @GetMapping
    public List<Subject> listSubjects() {
        return subjectRepository.findAll(Sort.by("name"));
    }

    @GetMapping("/{name}/tutors")
    public List<TutorProfile> tutorsForSubject(@PathVariable String name) {
        return tutorRepository.findByAcademicInfoSubjectsToTeachContainingIgnoreCase(name);
    }
}
