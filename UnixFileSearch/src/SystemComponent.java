import java.util.List;

public interface SystemComponent {
    SystemComponentType getType();

    List<SystemComponent> getChildren();

    SystemComponentMetadata getMetadata();

    String getAbsolutePath();
}
