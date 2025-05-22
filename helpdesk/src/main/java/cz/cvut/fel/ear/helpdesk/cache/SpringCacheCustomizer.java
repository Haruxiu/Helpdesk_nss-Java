//package cz.cvut.fel.ear.helpdesk.cache;
//
//import com.github.benmanes.caffeine.cache.Caffeine;
//import org.springframework.cache.Cache;
//import org.springframework.cache.caffeine.CaffeineCache;
//import org.springframework.cache.support.SimpleCacheManager;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//import java.util.Arrays;
//import java.util.concurrent.TimeUnit;
//
//@Configuration
//public class SpringCacheCustomizer {
//
//    @Bean
//    public SimpleCacheManager cacheManager() {
//        SimpleCacheManager manager = new SimpleCacheManager();
//
//        CaffeineCache commentCache = new CaffeineCache("comment", Caffeine.newBuilder()
//                .expireAfterWrite(5, TimeUnit.MINUTES)
//                .maximumSize(500)
//                .build());
//
//        CaffeineCache commentsCache = new CaffeineCache("comments", Caffeine.newBuilder()
//                .expireAfterWrite(15, TimeUnit.MINUTES)
//                .maximumSize(1000)
//                .build());
//
//        CaffeineCache customerCache = new CaffeineCache("customer", Caffeine.newBuilder()
//                .expireAfterWrite(30, TimeUnit.MINUTES)
//                .maximumSize(2000)
//                .build());
//
//        CaffeineCache issuesByEmployeeCache = new CaffeineCache("issuesByEmployee", Caffeine.newBuilder()
//                .expireAfterWrite(5, TimeUnit.MINUTES)
//                .maximumSize(1000)
//                .build());
//
//
//        manager.setCaches(Arrays.asList(
//                commentCache,
//                commentsCache,
//                customerCache,
//                issuesByEmployeeCache
//        ));
//
//        return manager;
//    }
//}
//
