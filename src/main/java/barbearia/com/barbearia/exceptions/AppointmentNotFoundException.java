package barbearia.com.barbearia.exceptions;

public class AppointmentNotFoundException extends RuntimeException {
    public AppointmentNotFoundException(){
        super("Agendamento não encontrado");
    }

    public AppointmentNotFoundException(String message) {
        super(message);
    }
}
