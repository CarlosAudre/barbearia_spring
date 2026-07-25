package barbearia.com.barbearia.exceptions;

public class CatalogItemNotFoundException extends RuntimeException{
    public CatalogItemNotFoundException(){
        super("Serviço não encontrado");
    }

    public CatalogItemNotFoundException(String message){
        super(message);
    }
}
