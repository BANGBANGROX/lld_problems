import java.util.List;

public class OrFilter implements Filter {
    private final List<Filter> filters;

    public OrFilter(final List<Filter> filters) {
        this.filters = filters;
    }

    @Override
    public boolean isValid(final SystemComponent systemComponent) {
        for (final Filter filter : filters) {
            if (filter.isValid(systemComponent)) {
                return true;
            }
        }

        return false;
    }
}
