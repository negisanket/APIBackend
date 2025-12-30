package cleanup;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public final class ResourceTracker {

    private static final Map<ResourceType, Set<Long>> TRACKER =
            new ConcurrentHashMap<>();

    private ResourceTracker() {}

    static {
        for (ResourceType type : ResourceType.values()) {
            TRACKER.put(type, ConcurrentHashMap.newKeySet());
        }
    }

    public static void track(ResourceType type, Long id) {
        if (id != null) {
            TRACKER.get(type).add(id);
        }
    }

    public static Set<Long> get(ResourceType type) {
        return TRACKER.get(type);
    }

    public static void clear(ResourceType type) {
        TRACKER.get(type).clear();
    }

    public static void clearAll() {
        TRACKER.values().forEach(Set::clear);
    }
}
