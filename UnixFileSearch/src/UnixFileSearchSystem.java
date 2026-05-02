import java.util.List;

public class UnixFileSearchSystem implements FileSearchSystem {
    @Override
    public List<SystemComponent> search(final FileSearchRequest fileSearchRequest) {
        final FileSearchManager manager = FileSearchManagerFactory.getFileSearchManager(
                fileSearchRequest.getRoot());

        return manager.search(
                fileSearchRequest.getRoot(),
                fileSearchRequest.getFilter(),
                fileSearchRequest.getMaxDepth()
        );
    }
}
