@Service
public class AQIService {

    private final RestTemplate restTemplate;
    private final Cache<String, AQIResponseDto> cache;
    private final String baseUrl;
    private final String apiKey;

    public AQIService(RestTemplateBuilder builder,
                      Cache<String, AQIResponseDto> cache,
                      @Value("${aqi.api.base-url}") String baseUrl,
                      @Value("${aqi.api.key}") String apiKey) {
        this.restTemplate = builder.build();
        this.cache = cache;
        this.baseUrl = baseUrl;
        this.apiKey = apiKey;
    }

    public AQIResponseDto getAQI(String city) {
        String key = city.toLowerCase();

        AQIResponseDto cached = cache.getIfPresent(key);
        if (cached != null) return cached;

        String url = baseUrl + "/" + city + "/?token=" + apiKey;

        try {
            JsonNode response = restTemplate.getForObject(url, JsonNode.class);

            if (!response.path("status").asText().equals("ok"))
                throw new CityNotFoundException(city);

            JsonNode data = response.path("data");

            AQIResponseDto dto = mapToDTO(data, response);
            cache.put(key, dto);
            return dto;

        } catch (Exception e) {
            throw new ExternalAPIException(e.getMessage());
        }
    }

    private AQIResponseDto mapToDTO(JsonNode data, JsonNode raw) {
        AQIResponseDto dto = new AQIResponseDto();
        dto.setCity(data.path("city").path("name").asText());
        dto.setAqi(data.path("aqi").asInt());
        dto.setDominentPollutant(data.path("dominentpol").asText());

        JsonNode iaqi = data.path("iaqi");
        dto.setPm25(iaqi.path("pm25").path("v").asDouble());
        dto.setPm10(iaqi.path("pm10").path("v").asDouble());
        dto.setNo2(iaqi.path("no2").path("v").asDouble());
        dto.setO3(iaqi.path("o3").path("v").asDouble());
        dto.setCo(iaqi.path("co").path("v").asDouble());
        dto.setTemperature(iaqi.path("t").path("v").asDouble());
        dto.setHumidity(iaqi.path("h").path("v").asDouble());

        dto.setCategory(getCategory(dto.getAqi()));
        dto.setRawVendorResponse(raw);

        return dto;
    }

    private String getCategory(int aqi) {
        if (aqi <= 50) return "Good";
        if (aqi <= 100) return "Moderate";
        if (aqi <= 150) return "Unhealthy for Sensitive Groups";
        if (aqi <= 200) return "Unhealthy";
        if (aqi <= 300) return "Very Unhealthy";
        return "Hazardous";
    }
}
