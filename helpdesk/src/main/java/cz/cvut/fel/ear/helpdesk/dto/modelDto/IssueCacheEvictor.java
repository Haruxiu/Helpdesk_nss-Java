package cz.cvut.fel.ear.helpdesk.dto.modelDto;

import cz.cvut.fel.ear.helpdesk.config.cache.RedisCacheConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Component;

/**
 * Utility class for evicting issue-related caches.
 */
@Component
public class IssueCacheEvictor {

    private final Cache issueCache;
    private final Cache employeesByIssueCache;
    private final Cache issueUpdatesByIssueCache;
    private final Cache issuesByEmployeeCache;

    @Autowired
    public IssueCacheEvictor(CacheManager cacheManager) {
        this.issueCache = cacheManager.getCache(RedisCacheConfig.ISSUE_CACHE);
        this.employeesByIssueCache = cacheManager.getCache(RedisCacheConfig.EMPLOYEES_BY_ISSUE_CACHE);
        this.issueUpdatesByIssueCache = cacheManager.getCache(RedisCacheConfig.ISSUE_UPDATES_BY_ISSUE_CACHE);
        this.issuesByEmployeeCache = cacheManager.getCache(RedisCacheConfig.ISSUES_BY_EMPLOYEE_CACHE);
    }

    public void evictAllRelatedToIssue(Long issueId) {
        if (issueCache != null) {
            issueCache.evict(issueId);
        }
        if (employeesByIssueCache != null) {
            employeesByIssueCache.evict(issueId);
        }
        if (issueUpdatesByIssueCache != null) {
            issueUpdatesByIssueCache.evict(issueId);
        }
        if (issuesByEmployeeCache != null) {
            issuesByEmployeeCache.clear();
        }
    }
}
