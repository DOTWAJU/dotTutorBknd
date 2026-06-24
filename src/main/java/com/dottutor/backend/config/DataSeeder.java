package com.dottutor.backend.config;

import com.dottutor.backend.student.StudentProfile;
import com.dottutor.backend.student.StudentRepository;
import com.dottutor.backend.subject.Subject;
import com.dottutor.backend.subject.SubjectRepository;
import com.dottutor.backend.tutor.AcademicInfo;
import com.dottutor.backend.tutor.BasicInfo;
import com.dottutor.backend.tutor.TutorProfile;
import com.dottutor.backend.tutor.TutorRepository;
import com.dottutor.backend.tutor.TutorStatus;
import com.dottutor.backend.user.Role;
import com.dottutor.backend.user.User;
import com.dottutor.backend.user.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * Seeds demo accounts and the subject catalogue on startup so the frontend's
 * demo credentials work out of the box. Idempotent: only inserts what is missing.
 * Disable with {@code app.seed.enabled=false}.
 */
@Component
@Slf4j
@RequiredArgsConstructor
@ConditionalOnProperty(name = "app.seed.enabled", havingValue = "true", matchIfMissing = true)
public class DataSeeder implements CommandLineRunner {

    private static final List<String> SUBJECTS = List.of(
            "Mathematics", "English", "Physics", "Chemistry", "Biology", "Computer Science",
            "Economics", "Business Studies", "Literature", "History", "Geography", "Government",
            "Music", "Art", "French", "Spanish", "Yoruba", "Igbo", "Hausa", "Arabic");

    private final UserRepository userRepository;
    private final StudentRepository studentRepository;
    private final TutorRepository tutorRepository;
    private final SubjectRepository subjectRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        seedSubjects();
        seedAdmin();
        seedStudent();
        seedTutor();
    }

    private void seedSubjects() {
        int created = 0;
        for (String name : SUBJECTS) {
            if (!subjectRepository.existsByName(name)) {
                subjectRepository.save(Subject.builder().name(name).build());
                created++;
            }
        }
        if (created > 0) {
            log.info("Seeded {} subjects", created);
        }
    }

    private void seedAdmin() {
        String email = "admin@dot-tutor.com";
        if (userRepository.existsByEmailIgnoreCase(email)) {
            return;
        }
        userRepository.save(User.builder()
                .fullName("Admin User")
                .email(email)
                .password(passwordEncoder.encode("admin123"))
                .role(Role.ADMIN)
                .build());
        log.info("Seeded demo admin: {}", email);
    }

    private void seedStudent() {
        String email = "student@dot-tutor.com";
        if (userRepository.existsByEmailIgnoreCase(email)) {
            return;
        }
        User user = userRepository.save(User.builder()
                .fullName("John Doe")
                .email(email)
                .password(passwordEncoder.encode("student123"))
                .role(Role.STUDENT)
                .build());

        if (!studentRepository.existsByEmailIgnoreCase(email)) {
            studentRepository.save(StudentProfile.builder()
                    .userId(user.getId())
                    .fullName("John Doe")
                    .email(email)
                    .country("Nigeria")
                    .build());
        }
        log.info("Seeded demo student: {}", email);
    }

    private void seedTutor() {
        String email = "tutor@dot-tutor.com";
        if (userRepository.existsByEmailIgnoreCase(email)) {
            return;
        }
        User user = userRepository.save(User.builder()
                .fullName("Sarah Johnson")
                .email(email)
                .password(passwordEncoder.encode("tutor123"))
                .role(Role.TUTOR)
                .build());

        BasicInfo basicInfo = BasicInfo.builder()
                .firstName("Sarah")
                .lastName("Johnson")
                .fullName("Sarah Johnson")
                .email(email)
                .phoneNumber("+234 123 456 7890")
                .address("123 Education Street, Lagos")
                .gender("Female")
                .build();

        AcademicInfo academicInfo = AcademicInfo.builder()
                .biography("Experienced mathematics tutor with over 10 years of teaching experience.")
                .subjectsToTeach(List.of("Mathematics", "Physics", "Chemistry"))
                .levelsOfEducation(List.of("Secondary Education", "High School", "Undergraduate"))
                .languages("English")
                .highestDegree("Master's Degree")
                .lessonMode("Hybrid")
                .currency("Naira (₦)")
                .costPerLesson("5000")
                .courseOfStudy("Mathematics Education")
                .institution("University of Lagos")
                .graduationYear("2015")
                .availableDays(List.of("Monday", "Wednesday", "Friday"))
                .availableTimes(Map.of(
                        "Monday", List.of("9:00 AM", "10:00 AM", "2:00 PM", "4:00 PM"),
                        "Wednesday", List.of("10:00 AM", "11:00 AM", "3:00 PM", "5:00 PM"),
                        "Friday", List.of("9:00 AM", "1:00 PM", "3:00 PM", "4:00 PM")))
                .build();

        if (!tutorRepository.existsByEmailIgnoreCase(email)) {
            tutorRepository.save(TutorProfile.builder()
                    .userId(user.getId())
                    .fullName("Sarah Johnson")
                    .email(email)
                    .phoneNumber(basicInfo.getPhoneNumber())
                    .address(basicInfo.getAddress())
                    .gender(basicInfo.getGender())
                    .basicInfo(basicInfo)
                    .academicInfo(academicInfo)
                    .status(TutorStatus.APPROVED)
                    .activated(true)
                    .rating(4.8)
                    .reviews(124)
                    .totalLessons(340)
                    .build());
        }
        log.info("Seeded demo tutor: {}", email);
    }
}
