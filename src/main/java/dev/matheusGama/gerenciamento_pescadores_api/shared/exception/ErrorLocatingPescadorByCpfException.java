package dev.matheusGama.gerenciamento_pescadores_api.shared.exception;

public class ErrorLocatingPescadorByCpfException extends RuntimeException {
    public ErrorLocatingPescadorByCpfException(String message) {
        super(message);
    }
}
