package barbearia.com.barbearia.exceptions;

public class CatalogItemAlreadyExistsException extends RuntimeException{
    public CatalogItemAlreadyExistsException(){
        super("Esse serviço já existe");
    }
    public CatalogItemAlreadyExistsException(String message){
        super(message);
    }
}
