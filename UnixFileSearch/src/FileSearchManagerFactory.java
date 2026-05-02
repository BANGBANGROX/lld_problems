public class FileSearchManagerFactory {
    public static FileSearchManager getFileSearchManager(final SystemComponent root) {
        return new UnixFileSearchManager();
    }
}
