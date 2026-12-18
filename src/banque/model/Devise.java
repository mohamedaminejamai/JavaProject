package banque.model;

public class Devise {
    private String code;
    private String symbole;

    public Devise(String code, String symbole) {
        this.code = code;
        this.symbole = symbole;
    }

    public String getCode() {
        return code;
    }

    public String getSymbole() {
        return symbole;
    }

    @Override
    public String toString() {
        return code + " (" + symbole + ")";
    }
}