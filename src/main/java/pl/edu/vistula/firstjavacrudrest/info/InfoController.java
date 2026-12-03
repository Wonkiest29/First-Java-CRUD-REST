package pl.edu.vistula.firstjavacrudrest.info;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/info")
public class InfoController {

    private final String studentId;
    private final String applicationName;
    private final String version;

    public InfoController(@Value("${app.student-id}") String studentId,
                          @Value("${app.application-name}") String applicationName,
                          @Value("${app.version}") String version) {
        this.studentId = studentId;
        this.applicationName = applicationName;
        this.version = version;
    }

    @GetMapping
    @Operation(summary = "Application information")
    public InfoResponse info() {
        return new InfoResponse(studentId, applicationName, version);
    }
}
