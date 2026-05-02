import java.util.List;

public interface FileSearchSystem {
    List<SystemComponent> search(final FileSearchRequest fileSearchRequest);
}
