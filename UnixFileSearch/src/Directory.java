import java.util.List;

public class Directory implements SystemComponent {
    private final SystemComponentMetadata directoryMetadata;
    private final List<SystemComponent> children;
    private final String absolutePath;

    public Directory(
            final SystemComponentMetadata directoryMetadata,
            final List<SystemComponent> children,
            final String absolutePath
    ) {
        this.directoryMetadata = directoryMetadata;
        this.children = children;
        this.absolutePath = absolutePath;
    }

    @Override
    public SystemComponentType getType() {
        return SystemComponentType.DIRECTORY;
    }

    @Override
    public List<SystemComponent> getChildren() {
        return this.children;
    }

    @Override
    public SystemComponentMetadata getMetadata() {
        return this.directoryMetadata;
    }

    @Override
    public String getAbsolutePath() {
        return this.absolutePath;
    }
}
