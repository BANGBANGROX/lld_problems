import java.util.List;

public class Main {
    public static void main(final String[] args) {
        // 1. Setup Platform and System
        final PlatformDetails platform = new UnixPlatform();
        final FileSearchSystem searchSystem = FileSearchSystemFactory.getFileSearchSystem(platform);

        // 2. Mocking the "Control Plane": Build a manual File Tree
        // Create some files
        final SystemComponent file1 = new File(new MockMetadata("script.sh", 500), "/root/script.sh");
        final SystemComponent file2 = new File(new MockMetadata("data.csv", 2000), "/root/data.csv");
        final SystemComponent file3 = new File(new MockMetadata("notes.txt", 100), "/root/subdir/notes.txt");

        // Create a directory and add a child
        final Directory subdir = new Directory(
                new MockMetadata("subdir", 0),
                List.of(file3),
                "/root/subdir"
        );

        // Create the root directory
        final Directory rootDir = new Directory(
                new MockMetadata("root", 0),
                List.of(file1, file2, subdir),
                "/root"
        );

        // 3. Define search criteria: Name matches *.sh OR Size > 1000
        final Filter nameFilter = new NameRegexFilter(".*\\.sh");
        final Filter sizeFilter = new SizeGreaterThanFilter(1000);
        final Filter compositeFilter = new OrFilter(List.of(nameFilter, sizeFilter));

        // 4. Create the Request
        final FileSearchRequest request = new FileSearchRequest() {
            @Override public SystemComponent getRoot() { return rootDir; }
            @Override public Filter getFilter() { return compositeFilter; }
            @Override public int getMaxDepth() { return 2; } // Radius of 2
        };

        // 5. Execute Search
        final List<SystemComponent> results = searchSystem.search(request);

        // 6. Print Results
        System.out.println("Search Results:");
        for (final SystemComponent match : results) {
            System.out.println("Found: " + match.getAbsolutePath() +
                    " (Size: " + match.getMetadata().getSize() + ")");
        }
    }

    // Quick helper for Mocking Metadata
    static class MockMetadata implements SystemComponentMetadata {
        private String name;
        private long size;
        MockMetadata(String n, long s) { this.name = n; this.size = s; }
        @Override public long getSize() { return size; }
        @Override public String getName() { return name; }
    }
}