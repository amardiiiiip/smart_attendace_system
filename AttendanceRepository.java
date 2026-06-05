package smartattendance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import smartattendance.entity.Attendance;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
}