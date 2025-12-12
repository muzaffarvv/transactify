package uz.pdp.transactionv.config

import io.swagger.v3.oas.models.OpenAPI
import io.swagger.v3.oas.models.info.Info
import io.swagger.v3.oas.models.info.Contact
import io.swagger.v3.oas.models.info.License
import io.swagger.v3.oas.models.servers.Server
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class SwaggerConfig {

    @Bean
    fun customOpenAPI(): OpenAPI {
        return OpenAPI()
            .info(
                Info()
                    .title("E-Commerce Transaction (basic) API")
                    .version("1.0.0")
                    .description("""
                        E-Commerce tizimi uchun REST API.
                        
                        Asosiy funksiyalar:
                        - Foydalanuvchilarni boshqarish (ADMIN va USER rollari)
                        - Kategoriya va mahsulotlarni boshqarish
                        - Hisobga pul qo'shish
                        - Mahsulot sotib olish (tranzaksiyalar)
                        - Tranzaksiyalar tarixi
                        - Depozit tarixi
                    """.trimIndent())
                    .contact(
                        Contact()
                            .name("API Support")
                            .email("support@gmail.com")
                            .url("https://pdp.uz")
                    )
                    .license(
                        License()
                            .name("Apache 2.0")
                            .url("https://www.apache.org/licenses/LICENSE-2.0.html")
                    )
            )
            .servers(
                listOf(
                    Server()
                        .url("http://localhost:8080/api")
                        .description("Development server")
                )
            )
    }
}