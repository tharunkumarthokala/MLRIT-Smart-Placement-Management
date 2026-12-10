package in.mlrit.placement;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
interface StudentRepository extends JpaRepository<Student,Long>{ Optional<Student> findByRollNumber(String rollNumber); }
interface UserAccountRepository extends JpaRepository<UserAccount,Long>{ Optional<UserAccount> findByUsername(String username); Optional<UserAccount> findByStudentId(Long studentId); }
interface CompanyRepository extends JpaRepository<Company,Long>{ Optional<Company> findByName(String name); }
interface DriveRepository extends JpaRepository<Drive,Long>{}
interface PlacementRepository extends JpaRepository<Placement,Long>{}
interface ApplicationRepository extends JpaRepository<ApplicationRecord,Long>{ List<ApplicationRecord> findByStudentId(Long studentId); Optional<ApplicationRecord> findByStudentIdAndDriveId(Long studentId,Long driveId); }
interface InterviewRepository extends JpaRepository<Interview,Long>{ List<Interview> findByStudentId(Long studentId); }
interface AnnouncementRepository extends JpaRepository<Announcement,Long>{ List<Announcement> findByActiveTrueOrderByCreatedAtDesc(); }
