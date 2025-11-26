@Configuration
public class CacheConfig {

    @Value("${cache.aqi.ttl-seconds}")
    private int ttl;

    @Value("${cache.aqi.max-size}")
    private int maxSize;

    @Bean
    public Cache<String, AQIResponseDto> aqiCache() {
        return Caffeine.newBuilder()
                .expireAfterWrite(Duration.ofSeconds(ttl))
                .maximumSize(maxSize)
                .build();
    }
}
