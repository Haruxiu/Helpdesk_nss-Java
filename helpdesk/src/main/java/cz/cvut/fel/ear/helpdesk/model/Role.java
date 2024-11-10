package cz.cvut.fel.ear.helpdesk.model;

public enum Role {
    CUSTOMER("ROLE_CUSTOMER"), MANAGER("ROLE_MANAGER"), EMPLOYEE("ROLE_EMPLOYEE");

    private final String name;

    Role(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}
