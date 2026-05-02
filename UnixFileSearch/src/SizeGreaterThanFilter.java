public class SizeGreaterThanFilter implements Filter {
    private final long minSize;

    public SizeGreaterThanFilter(final long minSize) {
        this.minSize = minSize;
    }

    @Override
    public boolean isValid(final SystemComponent systemComponent) {
        return systemComponent.getMetadata().getSize() > minSize;
    }
}
