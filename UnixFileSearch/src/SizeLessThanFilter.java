public class SizeLessThanFilter implements Filter {
    private final long maxSize;

    public SizeLessThanFilter(long maxSize) {
        this.maxSize = maxSize;
    }

    @Override
    public boolean isValid(final SystemComponent systemComponent) {
        return systemComponent.getMetadata().getSize() < maxSize;
    }
}
