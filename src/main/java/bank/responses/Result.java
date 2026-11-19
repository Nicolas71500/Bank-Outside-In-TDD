package bank.responses;

public class Result<T> {
    private final T success;
    private final String error;

    private Result(T success, String error) {
        this.success = success;
        this.error = error;
    }

    public static <T> Result<T> failure(String error) {
        return new Result<>(null, error);
    }

    public String error() {
        return error;
    }
}
