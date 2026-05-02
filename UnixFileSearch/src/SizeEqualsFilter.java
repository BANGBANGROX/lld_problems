public class SizeEqualsFilter implements Filter {
    private final long expectedSize;

    public SizeEqualsFilter(final long expectedSize) {
        this.expectedSize = expectedSize;
    }

    @Override
    public boolean isValid(final SystemComponent systemComponent) {
        return systemComponent.getMetadata().getSize() == expectedSize;
    }
}
