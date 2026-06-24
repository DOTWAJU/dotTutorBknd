package com.dottutor.backend.tutor;

import com.dottutor.backend.common.exception.ResourceNotFoundException;
import com.dottutor.backend.tutor.dto.TutorUpdateRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TutorService {

    private final TutorRepository tutorRepository;

    /** Public listing: only approved tutors are visible to students. */
    public List<TutorProfile> findApproved() {
        return tutorRepository.findByStatus(TutorStatus.APPROVED);
    }

    public List<TutorProfile> findAll() {
        return tutorRepository.findAll();
    }

    public TutorProfile findById(String id) {
        return tutorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tutor", id));
    }

    public TutorProfile findByEmail(String email) {
        return tutorRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new ResourceNotFoundException("Tutor profile not found for " + email));
    }

    public List<TutorProfile> findPending() {
        return tutorRepository.findByStatus(TutorStatus.PENDING);
    }

    public TutorProfile approve(String id) {
        TutorProfile profile = findById(id);
        profile.setStatus(TutorStatus.APPROVED);
        profile.setActivated(true);
        return tutorRepository.save(profile);
    }

    public TutorProfile reject(String id) {
        TutorProfile profile = findById(id);
        profile.setStatus(TutorStatus.REJECTED);
        profile.setActivated(false);
        return tutorRepository.save(profile);
    }

    public TutorProfile update(String email, TutorUpdateRequest request) {
        TutorProfile profile = findByEmail(email);
        if (request.basicInfo() != null) {
            profile.setBasicInfo(request.basicInfo());
            if (request.basicInfo().getFullName() != null) profile.setFullName(request.basicInfo().getFullName());
            if (request.basicInfo().getPhoneNumber() != null) profile.setPhoneNumber(request.basicInfo().getPhoneNumber());
            if (request.basicInfo().getAddress() != null) profile.setAddress(request.basicInfo().getAddress());
            if (request.basicInfo().getGender() != null) profile.setGender(request.basicInfo().getGender());
        }
        if (request.academicInfo() != null) {
            profile.setAcademicInfo(request.academicInfo());
        }
        return tutorRepository.save(profile);
    }
}
