import java.util.List;

public class File implements SystemComponent {
    private final SystemComponentMetadata fileMetadata;
    private final String absolutePath;

    public File(final SystemComponentMetadata fileMetadata, final String absolutePath) {
        this.fileMetadata = fileMetadata;
        this.absolutePath = absolutePath;
    }

    @Override
    public SystemComponentType getType() {
        return SystemComponentType.FILE;
    }

    @Override
    public List<SystemComponent> getChildren() {
        return List.of();
    }

    @Override
    public SystemComponentMetadata getMetadata() {
        return this.fileMetadata;
    }

    @Override
    public String getAbsolutePath() {
        return this.absolutePath;
    }
}
