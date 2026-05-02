import java.util.List;

public class AndFilter implements Filter {
    private final List<Filter> filters;

    public AndFilter(final List<Filter> filters) {
        this.filters = filters;
    }

    @Override
    public boolean isValid(final SystemComponent systemComponent) {
        for (final Filter filter : filters) {
            if (!filter.isValid(systemComponent)) {
                return false;
            }
        }

        return true;
    }
}
