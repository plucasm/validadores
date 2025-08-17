package negocio.interfaces;

public interface ValidadorStrategy {
    boolean validar(String dado);
    String getTipo();
}
