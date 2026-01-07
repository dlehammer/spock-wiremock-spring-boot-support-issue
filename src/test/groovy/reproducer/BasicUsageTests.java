package reproducer;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.contract.wiremock.AutoConfigureWireMock;
import org.springframework.web.client.RestClient;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

@AutoConfigureWireMock(port = 0)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class BasicUsageTests {

    @Value("${wiremock.server.port}")
    private Integer wiremockServerPort;

    /**
     * Adapted from <a href="https://wiremock.org/docs/spring-boot/#basic-usage">basic usage</a>.
     */
    @Test
    void returns_a_ping() {
        stubFor(get("/ping").willReturn(ok("pong")));

        RestClient client = RestClient.create();
        String body = client.get()
                .uri("http://localhost:" + wiremockServerPort + "/ping")
                .retrieve()
                .body(String.class);

        assertThat(body, is("pong"));
    }

}
