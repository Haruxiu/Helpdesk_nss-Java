package cz.cvut.fel.ear.helpdesk.model;

public enum Emoji {
    SMILE("SMILE_FACE"),
    SAD("SAD_FACE"),
    NEUTRAL("NEUTRAL_FACE"),
    LIKE("THUMBS_UP"),
    DISLIKE("THUMBS_DOWN");

    private final String name;

    Emoji(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}
