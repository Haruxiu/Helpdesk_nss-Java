package cz.cvut.fel.ear.helpdesk.config.cache;

import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.data.redis.serializer.RedisSerializer;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

@Configuration
@EnableCaching
public class RedisCacheConfig {

    @Bean
    public CacheManager cacheManager(RedisConnectionFactory redisConnectionFactory) {
        // Default config with serialization and default TTL (10 mins)
        RedisCacheConfiguration defaultCacheConfig = RedisCacheConfiguration.defaultCacheConfig()
                .serializeValuesWith(
                        RedisSerializationContext.SerializationPair.fromSerializer(RedisSerializer.java()))
                .entryTtl(Duration.ofMinutes(10));

        //TTL per cache
        Map<String, RedisCacheConfiguration> cacheConfigs = new HashMap<>();
        cacheConfigs.put("comment", defaultCacheConfig.entryTtl(Duration.ofMinutes(5)));
        cacheConfigs.put("comments", defaultCacheConfig.entryTtl(Duration.ofMinutes(15)));
        cacheConfigs.put("customer", defaultCacheConfig.entryTtl(Duration.ofMinutes(30)));
        cacheConfigs.put("issuesByEmployee", defaultCacheConfig.entryTtl(Duration.ofMinutes(5)));
        cacheConfigs.put("issueUpdatesByIssue", defaultCacheConfig.entryTtl(Duration.ofMinutes(10)));
        cacheConfigs.put("employeesByIssue", defaultCacheConfig.entryTtl(Duration.ofMinutes(10)));
        cacheConfigs.put("issue", defaultCacheConfig.entryTtl(Duration.ofMinutes(20)));
        cacheConfigs.put("issueType", defaultCacheConfig.entryTtl(Duration.ofMinutes(20)));
        cacheConfigs.put("issueTypes", defaultCacheConfig.entryTtl(Duration.ofMinutes(30)));
        cacheConfigs.put("status", defaultCacheConfig.entryTtl(Duration.ofMinutes(20)));
        cacheConfigs.put("statuses", defaultCacheConfig.entryTtl(Duration.ofMinutes(30)));

        return RedisCacheManager.builder(redisConnectionFactory)
                .cacheDefaults(defaultCacheConfig)
                .withInitialCacheConfigurations(cacheConfigs)
                .build();
    }
}

