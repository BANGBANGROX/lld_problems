import java.util.Objects;

public class FileSearchSystemFactory {
    public static FileSearchSystem getFileSearchSystem(final PlatformDetails platformDetails) {
        if (Objects.requireNonNull(platformDetails.getPlatformType()) == PlatformType.UNIX_BASED) {
            return new UnixFileSearchSystem();
        }

        throw new IllegalArgumentException("Unsupported platform type : " +
                platformDetails.getPlatformType());
    }
}
