package io.github.joaovale23.hexfolio;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.health.DataSourceHealthIndicator;
import org.springframework.context.ApplicationContext;

import static org.assertj.core.api.Assertions.assertThat;

@IntegrationTest
class HexfolioApplicationTests {

    @Autowired
    ApplicationContext context;

    @Test
    void contextLoads() {
    }

    /** O Render chama o health sem parar: se ele consultar o banco, o Neon nunca dorme e a cota do mês acaba. */
    @Test
    void healthCheckDoesNotQueryTheDatabase() {
        assertThat(context.getBeanNamesForType(DataSourceHealthIndicator.class)).isEmpty();
    }
}
