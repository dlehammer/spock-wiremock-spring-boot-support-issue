package reproducer

import com.github.tomakehurst.wiremock.WireMockServer
import com.github.tomakehurst.wiremock.client.WireMock
import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.web.client.RestClient
import org.wiremock.spring.EnableWireMock
import org.wiremock.spring.InjectWireMock
import spock.lang.Specification

import static com.github.tomakehurst.wiremock.client.WireMock.get
import static com.github.tomakehurst.wiremock.client.WireMock.ok
import static com.github.tomakehurst.wiremock.client.WireMock.stubFor

@EnableWireMock
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class BasicUsageSpec extends Specification {

    @InjectWireMock
    WireMockServer wireMockServer

    @Value('${wiremock.server.port}')
    Integer wiremockServerPort

    /**
     * Adapted from <a href="https://wiremock.org/docs/spring-boot/#basic-usage">basic usage</a>.
     */
    void returns_a_ping() {
        given:
            // workaround ~ disabling causes stubFor setup failure
            WireMock.configureFor('localhost', wiremockServerPort)

            stubFor(get('/ping').willReturn(ok('pong')))

            RestClient client = RestClient.create()

        when:
            String body = client.get()
                    .uri("http://localhost:${wiremockServerPort}/ping")
                    .retrieve()
                    .body(String)

        then:
            body == 'pong'

            wireMockServer
    }

}
