package cz.cvut.fel.ear.helpdesk.config.cache;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.jsontype.impl.LaissezFaireSubTypeValidator;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.serializer.Jackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

/**
 * Configuration class for setting up Redis cache in the application.
 * This class uses Spring's caching and configuration annotations to
 * establish and customize Redis caching behavior.
 **/
@Slf4j
@Configuration
@EnableCaching
public class RedisCacheConfig {

    // Cache names as constants for type safety
    public static final String COMMENT_CACHE = "comment";
    public static final String COMMENTS_CACHE = "comments";
    public static final String CUSTOMER_CACHE = "customer";
    public static final String ISSUES_BY_EMPLOYEE_CACHE = "issuesByEmployee";
    public static final String ISSUE_UPDATES_BY_ISSUE_CACHE = "issueUpdatesByIssue";
    public static final String EMPLOYEES_BY_ISSUE_CACHE = "employeesByIssue";
    public static final String ISSUE_CACHE = "issue";
    public static final String ISSUE_TYPE_CACHE = "issueType";
    public static final String ISSUE_TYPES_CACHE = "issueTypes";
    public static final String STATUS_CACHE = "status";
    public static final String STATUSES_CACHE = "statuses";

    /**
     * Creates and configures the default {@link RedisCacheConfiguration} to be used for Redis caching.
     * This configuration sets up a custom serializer using {@link Jackson2JsonRedisSerializer} with a
     * {@link ObjectMapper} that is configured to handle Java time modules, disable timestamps, and
     * enable default typing for non-final classes.
     *
     *
     * @return a {@link RedisCacheConfiguration} instance configured with the custom serialization
     *         and null value caching disabled.
     */
    @Bean
    public RedisCacheConfiguration defaultCacheConfig() {
        ObjectMapper objectMapper = new ObjectMapper()
                .registerModule(new JavaTimeModule())
                .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)
                .activateDefaultTyping(
                        LaissezFaireSubTypeValidator.instance,
                        ObjectMapper.DefaultTyping.NON_FINAL,
                        JsonTypeInfo.As.PROPERTY
                );

        Jackson2JsonRedisSerializer<Object> serializer =
                new Jackson2JsonRedisSerializer<>(objectMapper, Object.class);

        return RedisCacheConfiguration.defaultCacheConfig()
                .serializeValuesWith(
                        RedisSerializationContext.SerializationPair.fromSerializer(serializer)
                )
                .disableCachingNullValues();
    }

    /**
     * Configures and returns a {@link CacheManager} implementation that manages Redis-based caches.
     * This method sets up specific Time-To-Live (TTL) configurations for different caches based on their usage patterns,
     * ensuring optimized performance and resource utilization.
     *
     * @param redisConnectionFactory the {@link RedisConnectionFactory} used to establish connections to the Redis server
     * @return a fully configured {@link CacheManager} instance with predefined cache configurations
     */
    @Bean
    public CacheManager cacheManager(RedisConnectionFactory redisConnectionFactory) {
        Map<String, RedisCacheConfiguration> cacheConfigs = new HashMap<>();

        // Frequently updated caches (shorter TTL)
        cacheConfigs.put(COMMENT_CACHE, defaultCacheConfig().entryTtl(Duration.ofMinutes(5)));
        cacheConfigs.put(COMMENTS_CACHE, defaultCacheConfig().entryTtl(Duration.ofMinutes(10)));
        cacheConfigs.put(ISSUES_BY_EMPLOYEE_CACHE, defaultCacheConfig().entryTtl(Duration.ofMinutes(5)));

        // Stable data caches (longer TTL)
        cacheConfigs.put(CUSTOMER_CACHE, defaultCacheConfig().entryTtl(Duration.ofHours(1)));
        cacheConfigs.put(ISSUE_TYPE_CACHE, defaultCacheConfig().entryTtl(Duration.ofHours(2)));
        cacheConfigs.put(ISSUE_TYPES_CACHE, defaultCacheConfig().entryTtl(Duration.ofHours(4)));
        cacheConfigs.put(STATUS_CACHE, defaultCacheConfig().entryTtl(Duration.ofHours(2)));
        cacheConfigs.put(STATUSES_CACHE, defaultCacheConfig().entryTtl(Duration.ofHours(4)));

        // Medium volatility caches
        cacheConfigs.put(ISSUE_CACHE, defaultCacheConfig().entryTtl(Duration.ofMinutes(30)));
        cacheConfigs.put(ISSUE_UPDATES_BY_ISSUE_CACHE, defaultCacheConfig().entryTtl(Duration.ofMinutes(15)));
        cacheConfigs.put(EMPLOYEES_BY_ISSUE_CACHE, defaultCacheConfig().entryTtl(Duration.ofMinutes(15)));

        return RedisCacheManager.builder(redisConnectionFactory)
                .cacheDefaults(defaultCacheConfig())
                .withInitialCacheConfigurations(cacheConfigs)
                .build();
    }
}