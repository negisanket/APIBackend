package cleanup;

public class CleanupManager {

    private static final CleanupAdapter adapter = new CleanupAdapter();

    public static void cleanupAll() {

        // ---- Order matters ----
        ResourceTracker.get(ResourceType.PET)
                .forEach(adapter::deletePet);

        ResourceTracker.get(ResourceType.STORE)
                .forEach(adapter::deleteStore);

        ResourceTracker.clearAll();
    }
}
