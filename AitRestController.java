@RestController
@RequestMapping("/api/aqi")
public class AQIController {

    private final AQIService aqiService;

    public AQIController(AQIService aqiService) {
        this.aqiService = aqiService;
    }

    @GetMapping
    public ResponseEntity<?> getAQI(@RequestParam @NotBlank String city) {
        return ResponseEntity.ok(aqiService.getAQI(city));
    }
}
