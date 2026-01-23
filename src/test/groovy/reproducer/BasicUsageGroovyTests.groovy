package reproducer

import com.github.tomakehurst.wiremock.WireMockServer
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.web.client.RestClient
import org.wiremock.spring.EnableWireMock
import org.wiremock.spring.InjectWireMock

import static com.github.tomakehurst.wiremock.client.WireMock.*
import static org.hamcrest.MatcherAssert.assertThat
import static org.hamcrest.Matchers.is
import static org.junit.jupiter.api.Assertions.assertNotNull

/**
 * Groovy example similar to {@link BasicUsageTests}
 */
@EnableWireMock
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class BasicUsageGroovyTests {

    @InjectWireMock
    private WireMockServer wireMockServer

    @Value('${wiremock.server.port}')
    private Integer wiremockServerPort

    /**
     * Adapted from <a href="https://wiremock.org/docs/spring-boot/#basic-usage">basic usage</a> and
     * <a href="https://wiremock.org/docs/spring-boot/#injecting-wiremock-instances-into-the-test">injecting WireMock instances into the test</a>.
     */
    @Test
    void returns_a_ping() {
        stubFor(get('/ping').willReturn(ok('pong')))

        RestClient client = RestClient.create()
        String body = client.get()
                .uri("http://localhost:${wiremockServerPort}/ping")
                .retrieve()
                .body(String.class)

        assertThat(body, is('pong'))

        assertNotNull(wireMockServer)
    }

}
