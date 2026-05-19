package RestApis.demo.exceptions;

public class ResourceNotFoundException extends RuntimeException {
//                                        ↑
//                           extends RuntimeException so you don't
//                           need to declare it in method signatures
//                           (unchecked exception)

    public ResourceNotFoundException(String message) {
        super(message);
        // super() passes the message to RuntimeException
        // so ex.getMessage() returns it in the handler
    }
}