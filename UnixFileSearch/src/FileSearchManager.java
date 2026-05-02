import java.util.List;

public interface FileSearchManager {
    List<SystemComponent> search(
            final SystemComponent root,
            final Filter filter,
            final int maxDepth
    );
}
