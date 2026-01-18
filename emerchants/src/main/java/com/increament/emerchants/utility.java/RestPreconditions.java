

public class RestPreconditions {
    public static <T> T checkFound(T resource) {
        if (resource == null) {
            System.err.println("Data is empty");
        }
        return resource;
    }
}
