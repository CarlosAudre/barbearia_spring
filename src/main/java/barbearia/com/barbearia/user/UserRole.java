package barbearia.com.barbearia.user;

public enum UserRole {
    CLIENT("client"),
    BARBER("barber"),
    ADMIN("admin");

    private String role;

    UserRole(String role){
        this.role = role;
    }

    public String getRole() {
        return role;
    }
}
