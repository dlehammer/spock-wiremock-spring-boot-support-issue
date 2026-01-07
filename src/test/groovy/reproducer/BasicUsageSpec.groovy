package reproducer

import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.cloud.contract.wiremock.AutoConfigureWireMock
import org.springframework.web.client.RestClient
import spock.lang.Specification

import static com.github.tomakehurst.wiremock.client.WireMock.get
import static com.github.tomakehurst.wiremock.client.WireMock.ok
import static com.github.tomakehurst.wiremock.client.WireMock.stubFor

@AutoConfigureWireMock(port = 0)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class BasicUsageSpec extends Specification {

    @Value('${wiremock.server.port}')
    Integer wiremockServerPort

    /**
     * Adapted from <a href="https://wiremock.org/docs/spring-boot/#basic-usage">basic usage</a>.
     */
    void returns_a_ping() {
        given:
            stubFor(get('/ping').willReturn(ok('pong')))

            RestClient client = RestClient.create()

        when:
            String body = client.get()
                    .uri("http://localhost:${wiremockServerPort}/ping")
                    .retrieve()
                    .body(String)

        then:
            body == 'pong'
    }

}
