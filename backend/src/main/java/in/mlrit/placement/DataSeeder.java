package in.mlrit.placement;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Component
class DataSeeder implements CommandLineRunner {
    private final StudentRepository students;
    private final UserAccountRepository accounts;
    private final CompanyRepository companies;
    private final DriveRepository drives;
    private final PasswordHasher hasher;

    DataSeeder(StudentRepository students, UserAccountRepository accounts,
               CompanyRepository companies, DriveRepository drives, PasswordHasher hasher) {
        this.students = students;
        this.accounts = accounts;
        this.companies = companies;
        this.drives = drives;
        this.hasher = hasher;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (students.count() == 0) seedStudents();
        if (companies.count() == 0) seedCompaniesAndDrives();

        if (accounts.findByUsername("admin").isEmpty()) {
            UserAccount admin = new UserAccount();
            admin.username = "admin";
            admin.passwordHash = hasher.hash("Admin@123");
            admin.role = "ADMIN";
            accounts.save(admin);
        }

        for (Student student : students.findAll()) {
            if (accounts.findByUsername(student.rollNumber).isEmpty()) {
                UserAccount account = new UserAccount();
                account.username = student.rollNumber;
                account.passwordHash = hasher.hash("Student@123");
                account.role = "STUDENT";
                account.studentId = student.id;
                accounts.save(account);
            }
        }
    }

    private void seedStudents() {
        String[] first = {"Aarav", "Aadhya", "Vivaan", "Ananya", "Aditya", "Diya", "Arjun", "Ishita", "Reyansh", "Saanvi", "Vihaan", "Kavya", "Ishaan", "Myra", "Krishna", "Anika", "Rohan", "Tanvi", "Sai", "Pooja", "Karthik", "Sneha", "Rahul", "Keerthi", "Varun", "Nitya", "Akash", "Madhavi", "Pranav", "Harini"};
        String[] last = {"Sharma", "Reddy", "Kumar", "Patel", "Verma", "Rao", "Gupta", "Iyer", "Nair", "Das", "Mehta", "Naidu", "Singh", "Chowdary", "Kulkarni", "Joshi", "Mishra", "Pillai", "Bhat", "Yadav"};
        String[] branches = {"CSE", "CSE-AIML", "CSE-DS", "ECE", "EEE", "MECH", "AERO"};
        String[] cities = {"Hyderabad", "Warangal", "Vijayawada", "Guntur", "Visakhapatnam", "Karimnagar", "Nizamabad", "Bengaluru"};
        String[] pool = {"Java", "Python", "SQL", "React", "HTML", "CSS", "JavaScript", "Spring Boot", "Machine Learning", "AWS", "C", "Data Structures"};
        Random random = new Random(42);

        for (int i = 1; i <= 100; i++) {
            Student student = new Student();
            student.rollNumber = String.format("22A91A%04d", 500 + i);
            student.fullName = first[(i - 1) % first.length] + " " + last[(i * 7) % last.length];
            student.email = "student" + i + "@demo.mlrit.ac.in";
            student.phone = String.format("+91 90000%05d", i);
            student.branch = branches[random.nextInt(branches.length)];
            student.gender = i % 2 == 0 ? "Female" : "Male";
            student.city = cities[random.nextInt(cities.length)];
            student.graduationYear = 2026;
            student.cgpa = Math.round((6.2 + random.nextDouble() * 3.7) * 100.0) / 100.0;
            List<String> skills = new ArrayList<>();
            for (int k = 0; k < 4; k++) {
                String skill = pool[random.nextInt(pool.length)];
                if (!skills.contains(skill)) skills.add(skill);
            }
            student.skills = String.join(",", skills);
            students.save(student);
        }
    }

    private void seedCompaniesAndDrives() {
        String[][] data = {
                {"Microsoft", "Technology", "https://www.microsoft.com", "Hyderabad"},
                {"Amazon", "E-commerce & Cloud", "https://www.amazon.jobs", "Hyderabad"},
                {"ServiceNow", "Enterprise Software", "https://www.servicenow.com", "Hyderabad"},
                {"Palo Alto Networks", "Cybersecurity", "https://www.paloaltonetworks.com", "Bengaluru"},
                {"Boeing", "Aerospace", "https://www.boeing.com", "Hyderabad"},
                {"TCS", "IT Services", "https://www.tcs.com", "Hyderabad"},
                {"Infosys", "IT Services", "https://www.infosys.com", "Hyderabad"},
                {"Capgemini", "Consulting & IT", "https://www.capgemini.com", "Hyderabad"},
                {"Wipro", "IT Services", "https://www.wipro.com", "Hyderabad"},
                {"HCLTech", "IT Services", "https://www.hcltech.com", "Hyderabad"},
                {"Virtusa", "Digital Engineering", "https://www.virtusa.com", "Hyderabad"},
                {"EPAM Systems", "Software Engineering", "https://www.epam.com", "Hyderabad"},
                {"Cognizant", "IT Services", "https://www.cognizant.com", "Hyderabad"},
                {"Accenture", "Consulting & IT", "https://www.accenture.com", "Hyderabad"},
                {"Deloitte", "Consulting", "https://www.deloitte.com", "Hyderabad"}
        };
        List<Company> savedCompanies = new ArrayList<>();
        for (String[] row : data) {
            Company company = new Company();
            company.name = row[0];
            company.industry = row[1];
            company.website = row[2];
            company.location = row[3];
            company.description = "Sample recruiter reference. Verify current campus participation.";
            savedCompanies.add(companies.save(company));
        }

        String[] roles = {"Graduate Engineer Trainee", "Associate Software Engineer", "Java Developer", "Data Analyst", "Software Engineer"};
        for (int i = 0; i < savedCompanies.size(); i++) {
            Drive drive = new Drive();
            drive.company = savedCompanies.get(i);
            drive.role = roles[i % roles.length];
            drive.eligibleBranches = "CSE,CSE-AIML,CSE-DS,ECE,EEE";
            drive.requiredSkills = "Java,SQL,Problem Solving";
            drive.minCgpa = 6.5;
            drive.packageLpa = 4 + (i % 6) * 2;
            drive.driveDate = LocalDate.now().plusDays(15 + i * 3L);
            drive.applicationDeadline = LocalDate.now().plusDays(8 + i * 2L);
            drive.status = "UPCOMING";
            drive.description = "Sample campus drive. Confirm schedule with placement cell.";
            drives.save(drive);
        }
    }
}
