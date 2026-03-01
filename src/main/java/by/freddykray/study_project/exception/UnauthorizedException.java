package by.freddykray.study_project.exception;

public class UnauthorizedException extends RuntimeException {

    public UnauthorizedException() {
        super("Invalid credentials");
    }
}
