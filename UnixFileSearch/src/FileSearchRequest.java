public interface FileSearchRequest {
    static final int DEFAULT_MAX_DEPTH = 1000;

    SystemComponent getRoot();

    Filter getFilter();

    default int getMaxDepth() {
        return DEFAULT_MAX_DEPTH;
    }
}
