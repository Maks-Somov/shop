package ru.vtb.discounttapi.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cache.CacheManager;
import org.springframework.cache.concurrent.ConcurrentMapCacheManager;
import org.springframework.cloud.contract.wiremock.AutoConfigureWireMock;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.bean.override.mockito.MockitoSpyBean;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import ru.vtb.discountapi.DiscountApiApplication;
import ru.vtb.discountapi.mapper.DiscountMapper;
import ru.vtb.discountapi.repository.DiscountRepository;

import static ru.vtb.discountapi.service.impl.DiscountServiceImpl.CACHE_NAME;

@Testcontainers
@AutoConfigureMockMvc
@AutoConfigureWireMock(
        port = 0
)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        properties = {"spring.cloud.openfeign.client.config.discout-api.url=http://localhost:${wiremock.server.port}"})
@ActiveProfiles("test")
@ContextConfiguration(classes = {DiscountApiApplication.class})
public abstract class AbstractIntegrationTest {
    private static final String DATABASE_NAME = "product";

    @Autowired
    protected MockMvc mockMvc;

    @Autowired
    protected DiscountMapper discountMapper;

    @MockitoSpyBean
    protected DiscountRepository discountRepository;

    @MockitoSpyBean
    protected CacheManager cacheManager = new ConcurrentMapCacheManager(CACHE_NAME);

    @Autowired
    protected ObjectMapper objectMapper;

    @Container
    public static PostgreSQLContainer<?> POSTGRES_CONTAINER = new PostgreSQLContainer<>("postgres:12.3")
            .withReuse(true)
            .withUsername("sa")
            .withPassword("sa")
            .withDatabaseName(DATABASE_NAME);

    @DynamicPropertySource
    private static void overrideProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", POSTGRES_CONTAINER::getJdbcUrl);
        registry.add("spring.datasource.username", POSTGRES_CONTAINER::getUsername);
        registry.add("spring.datasource.password", POSTGRES_CONTAINER::getPassword);
    }

    @BeforeEach
    public void init() {
        discountRepository.deleteAll();
    }
}
