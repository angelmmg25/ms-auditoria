package cl.kiosko.ms_auditoria3.config;

import cl.kiosko.ms_auditoria3.websocket.AuditoriaWebSocketHandler;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {

    private final AuditoriaWebSocketHandler auditoriaWebSocketHandler;

    public WebSocketConfig(AuditoriaWebSocketHandler auditoriaWebSocketHandler) {
        this.auditoriaWebSocketHandler = auditoriaWebSocketHandler;
    }

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(auditoriaWebSocketHandler, "/ws/auditorias")
                .setAllowedOrigins("*");
    }
}