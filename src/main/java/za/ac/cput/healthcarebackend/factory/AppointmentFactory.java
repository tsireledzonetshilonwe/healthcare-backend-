package za.ac.cput.healthcarebackend.factory;

import za.ac.cput.healthcarebackend.entity.Appointment;
import za.ac.cput.healthcarebackend.entity.User;
import java.time.LocalDateTime;

public class AppointmentFactory {
    public static Appointment createAppointment(Long id, User user, String doctor, String department, LocalDateTime date, String status) {
        return Appointment.builder()
                .id(id)
                .user(user)
                .doctor(doctor)
                .department(department)
                .date(date)
                .status(status)
                .build();
    }
}

