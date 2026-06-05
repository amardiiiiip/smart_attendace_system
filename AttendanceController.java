package smartattendance.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import smartattendance.entity.Attendance;
import smartattendance.entity.Student;
import smartattendance.repository.AttendanceRepository;
import smartattendance.repository.StudentRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/api/attendance")
@CrossOrigin("*")
public class AttendanceController {

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private StudentRepository studentRepository;

    @PostMapping("/mark")
    public String markAttendance(@RequestParam String rollNumber) {

        Student student = studentRepository.findByRollNumber(rollNumber);

        if(student == null) {
            return "Student Not Found";
        }

        Attendance attendance = new Attendance();

        attendance.setStudentName(student.getName());
        attendance.setRollNumber(student.getRollNumber());
        attendance.setStudentClass(student.getStudentClass());
        attendance.setDate(LocalDate.now());
        attendance.setTime(LocalTime.now());
        attendance.setStatus("Present");

        attendanceRepository.save(attendance);

        return "Attendance Marked";
    }

    @GetMapping("/all")
    public List<Attendance> getAllAttendance() {

        return attendanceRepository.findAll();
    }
}