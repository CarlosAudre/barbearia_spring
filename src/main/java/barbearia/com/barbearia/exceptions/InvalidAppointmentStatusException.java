package barbearia.com.barbearia.exceptions;

public class InvalidAppointmentStatusException extends RuntimeException {
    public InvalidAppointmentStatusException(){
        super("Não é possível alterar o status de um agendamento que já foi finalizado ou cancelado.");
    }
    public InvalidAppointmentStatusException(String message) {
        super(message);
    }
}
