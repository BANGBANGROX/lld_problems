import java.util.ArrayList;
import java.util.List;

public class UnixFileSearchManager implements FileSearchManager {
    @Override
    public List<SystemComponent> search(
            final SystemComponent root,
            final Filter filter,
            final int maxDepth
    ) {
        final List<SystemComponent> results = new ArrayList<>();

        dfs(results, filter, root, 0, maxDepth);

        return results;
    }

    private void dfs(
            final List<SystemComponent> results,
            final Filter filter,
            final SystemComponent systemComponent,
            final int currentDepth,
            final int maxDepth
    ) {
        if (currentDepth > maxDepth) {
            return;
        }

        if (filter.isValid(systemComponent)) {
            results.add(systemComponent);
        }

        for (final SystemComponent child : systemComponent.getChildren()) {
            dfs(results, filter, child, currentDepth + 1, maxDepth);
        }
    }
}
