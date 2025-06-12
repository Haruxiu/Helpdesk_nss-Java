package cz.cvut.fel.ear.helpdesk.dto.modelDto;

import cz.cvut.fel.ear.helpdesk.config.cache.RedisCacheConfig;
import cz.cvut.fel.ear.helpdesk.dto.Issue.GetIssueResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Component;

import java.util.function.Supplier;

/**
 * Wrapper for issue caching logic.
 */
@Component
public class IssueCacheWrapper {
    private final Cache cache;

    @Autowired
    public IssueCacheWrapper(CacheManager cacheManager) {
        this.cache = cacheManager.getCache(RedisCacheConfig.ISSUE_CACHE);
    }

    public GetIssueResponse get(Long id, Supplier<GetIssueResponse> loader) {
        // 1. Try cache
        GetIssueResponse cached = cache.get(id, GetIssueResponse.class);
        if (cached != null) {
            return cached;
        }

        // 2. Load via supplier if cache miss
        GetIssueResponse response = loader.get();
        System.out.println("Fetching from DB...");

        // 3. Cache with TTL (configured in CacheManager)
        cache.put(id, response);
        return response;
    }

    public void evict(Long id) {
        cache.evict(id);
    }
}
