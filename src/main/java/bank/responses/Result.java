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

    public static <T> Result<T> success(T success) {
        return new Result<>(success, null);
    }

    public String error() {
        return error;
    }

    public boolean isSuccess() {
        return success != null;
    }
}
