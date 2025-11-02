package com.ace.job.recruitment.seed;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.ace.job.recruitment.entity.*;
import com.ace.job.recruitment.repository.*;

@Component
public class DummyDataSeeder implements CommandLineRunner {

    @Autowired private DepartmentRepository departmentRepository;
    @Autowired private PositionRepository positionRepository;
    @Autowired private VacancyRepository vacancyRepository;
    @Autowired private CandidateRepository candidateRepository;
    @Autowired private CandidateStatusRepository candidateStatusRepository;
    @Autowired private StatusRepository statusRepository;

    private final Random random = new Random();

    @Override
    public void run(String... args) throws Exception {
        // Do not reseed if we already have data
        if (vacancyRepository.count() > 0 || candidateRepository.count() > 0) {
            return;
        }

        // 1) Seed Departments
        String now = LocalDate.now().toString();
        int systemUserId = 1; // default admin id
        List<Department> departments = new ArrayList<>();
        for (String name : List.of("Engineering", "Sales", "Marketing", "HR", "Operations")) {
            Department d = new Department();
            d.setName(name);
            d.setAddress("Head Office");
            d.setCreatedDateTime(now);
            d.setCreatedUserId(systemUserId);
            departments.add(d);
        }
        departments = departmentRepository.saveAll(departments);

        // 2) Seed Positions
        List<Position> positions = new ArrayList<>();
        for (String name : List.of("Software Engineer", "QA Engineer", "Data Analyst", "Product Manager", "Designer")) {
            Position p = new Position();
            p.setName(name);
            p.setCreatedDateTime(now);
            p.setCreatedUserId(systemUserId);
            positions.add(p);
        }
        positions = positionRepository.saveAll(positions);

        // 3) Seed Vacancies
        List<Vacancy> vacancies = new ArrayList<>();
        for (Department d : departments) {
            for (Position p : positions) {
                for (int i = 0; i < 3; i++) {
                    Vacancy v = new Vacancy();
                    v.setRequirement("Strong fundamentals, willingness to learn");
                    v.setResponsibility("Contribute to team goals, write clean code, collaborate");
                    v.setDescription("Exciting opportunity for " + p.getName() + " in " + d.getName());
                    v.setPreference("Prior internship experience is a plus");
                    v.setStartWorkingDay("Mon");
                    v.setEndWorkingDay("Fri");
                    v.setStartWorkingHour("09:00");
                    v.setEndWorkingHour("18:00");
                    v.setSalary("" + (30000 + random.nextInt(40000)) + " per month");
                    v.setCount(1 + random.nextInt(5));
                    v.setType(random.nextBoolean() ? "Full-Time" : "Internship");
                    v.setReopenStatus(false);
                    v.setReopened(false);
                    v.setCreatedDate(LocalDate.now());
                    v.setCreatedTime(LocalTime.now());
                    v.setCreatedUserId(systemUserId);
                    v.setDueDate(LocalDate.now().plusDays(30 + random.nextInt(30)));
                    v.setActive(true);
                    v.setUrgent(random.nextBoolean());
                    v.setDepartment(d);
                    v.setPosition(p);
                    vacancies.add(v);
                }
            }
        }
        vacancies = vacancyRepository.saveAll(vacancies);

        // 4) Seed Candidates per vacancy with initial status "Received"
        Status received = statusRepository.findByName("Received");
        for (Vacancy v : vacancies) {
            int n = 5 + random.nextInt(6); // 5-10 candidates each
            for (int i = 0; i < n; i++) {
                Candidate c = new Candidate();
                c.setName(fakeName());
                c.setDob("1998-" + String.format("%02d", 1 + random.nextInt(12)) + "-" + String.format("%02d", 1 + random.nextInt(28)));
                c.setGender(random.nextBoolean());
                c.setPhone("9" + (100000000 + random.nextInt(899999999)));
                c.setEducation("B.Tech");
                c.setEmail("candidate" + System.nanoTime() % 100000 + "@example.com");
                c.setTechSkill("Java, Spring, SQL");
                c.setLanguageSkill("English");
                c.setMainTech("Java");
                c.setExp(random.nextBoolean() ? "Fresher" : (1 + random.nextInt(4)) + " yrs");
                c.setLevel(random.nextBoolean() ? "Junior" : "Mid");
                c.setExpectedSalary("" + (25000 + random.nextInt(30000)));
                c.setSubmitDate(LocalDate.now());
                c.setSubmitTime(LocalTime.now());
                c.setFile(new byte[0]);
                c.setFiletype("application/pdf");
                c.setEmploy(false);
                c.setEmployedUserId(0);
                c.setMailSent(false);
                c.setVacancy(v);
                Candidate saved = candidateRepository.save(c);

                if (received != null) {
                    CandidateStatus cs = new CandidateStatus();
                    cs.setCandidate(saved);
                    cs.setStatus(received);
                    cs.setDate(LocalDate.now().toString());
                    cs.setChangeStatusUserId(systemUserId);
                    candidateStatusRepository.save(cs);
                }
            }
        }
    }

    private String fakeName() {
        String[] first = {"Alex","Sam","Taylor","Jordan","Riya","Aarav","Isha","Nikhil","Priya","Rahul"};
        String[] last = {"Sharma","Patel","Gupta","Singh","Khan","Mehta","Kapoor","Das","Iyer","Rao"};
        return first[random.nextInt(first.length)] + " " + last[random.nextInt(last.length)];
    }
}
