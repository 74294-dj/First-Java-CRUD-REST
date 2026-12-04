package pl.vistula.customers;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/info")
public class InfoController {

    public record AppInfo(String studentId, String applicationName, String version) {
    }

    private final AppInfo info;

    public InfoController(@Value("${app.info.student-id}") String studentId,
                          @Value("${app.info.name}") String name,
                          @Value("${app.info.version}") String version) {
        this.info = new AppInfo(studentId, name, version);
    }

    // No Spring Security on the classpath, so this is open (no authentication)
    @GetMapping
    public AppInfo info() {
        return info;
    }
}
