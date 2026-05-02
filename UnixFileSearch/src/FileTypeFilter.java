public class FileTypeFilter implements Filter {
    private final SystemComponentType requiredType;

    public FileTypeFilter(final SystemComponentType requiredType) {
        this.requiredType = requiredType;
    }

    @Override
    public boolean isValid(final SystemComponent systemComponent) {
        return systemComponent.getType() == requiredType;
    }
}
