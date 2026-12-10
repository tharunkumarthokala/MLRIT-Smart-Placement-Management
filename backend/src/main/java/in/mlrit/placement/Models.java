package in.mlrit.placement;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity @Table(name="students")
class Student {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(unique=true, nullable=false) public String rollNumber;
 @Column(nullable=false) public String fullName;
 @Column(unique=true) public String email;
 public String phone, branch, gender, city, skills, resumeUrl, linkedInUrl, githubUrl;
 public int graduationYear;
 public double cgpa;
 @Transient public Boolean accountEnabled;
 public Student() {}
}
@Entity @Table(name="user_accounts")
class UserAccount {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(unique=true,nullable=false) public String username;
 @Column(nullable=false,length=300) public String passwordHash;
 @Column(name="account_role",nullable=false) public String role;
 @Column(unique=true) public Long studentId;
 public boolean enabled=true;
 @Column(name="token_version", nullable=false, columnDefinition="integer default 0") public int tokenVersion=0;
 public UserAccount() {}
}
@Entity @Table(name="companies")
class Company {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(unique=true,nullable=false) public String name;
 public String industry, website, location, description, contactEmail, contactPhone;
 public Company() {}
}
@Entity @Table(name="drives")
class Drive {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 public String role, eligibleBranches, requiredSkills, description;
 public double minCgpa, packageLpa;
 public LocalDate driveDate, applicationDeadline;
 @ManyToOne(fetch=FetchType.EAGER) public Company company;
 public String status="UPCOMING";
 public Drive() {}
}
@Entity @Table(name="placements")
class Placement {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @ManyToOne(fetch=FetchType.EAGER) public Student student;
 @ManyToOne(fetch=FetchType.EAGER) public Company company;
 public String role, batch, offerType;
 public double packageLpa;
 public LocalDate offerDate;
 public Placement() {}
}
@Entity @Table(name="applications", uniqueConstraints=@UniqueConstraint(columnNames={"student_id","drive_id"}))
class ApplicationRecord {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @ManyToOne(fetch=FetchType.EAGER) public Student student;
 @ManyToOne(fetch=FetchType.EAGER) public Drive drive;
 public String status="APPLIED", adminRemarks;
 public LocalDate appliedOn=LocalDate.now();
 public LocalDateTime updatedAt=LocalDateTime.now();
 public ApplicationRecord() {}
}
@Entity @Table(name="interviews")
class Interview {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @ManyToOne(fetch=FetchType.EAGER) public Student student;
 @ManyToOne(fetch=FetchType.EAGER) public Drive drive;
 public String roundName, mode, meetingLink, location, status="SCHEDULED", notes;
 public LocalDateTime scheduledAt;
 public Interview() {}
}
@Entity @Table(name="announcements")
class Announcement {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(nullable=false) public String title;
 @Column(length=4000) public String message;
 public String audience="ALL", createdBy="ADMIN";
 public LocalDateTime createdAt=LocalDateTime.now();
 public boolean active=true;
 public Announcement() {}
}
