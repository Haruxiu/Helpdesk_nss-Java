package cz.cvut.fel.ear.helpdesk.entities;

public enum Role {
    MANAGER("ROLE_MANAGER"), EMPLOYEE("ROLE_NORMAL_EMPLOYEE");
    private final String name;

    Role(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}
