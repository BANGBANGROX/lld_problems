public class NameRegexFilter implements Filter {
    private final String regex;

    public NameRegexFilter(final String regex) {
        this.regex = regex;
    }

    @Override
    public boolean isValid(final SystemComponent systemComponent) {
        return systemComponent.getMetadata().getName().matches(regex);
    }
}
