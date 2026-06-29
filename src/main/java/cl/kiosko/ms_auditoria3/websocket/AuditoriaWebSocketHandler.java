package cl.kiosko.ms_auditoria3.websocket;

import cl.kiosko.ms_auditoria3.DTO.AuditoriaResponseDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.io.IOException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class AuditoriaWebSocketHandler extends TextWebSocketHandler {

    private static final Logger log =
            LoggerFactory.getLogger(AuditoriaWebSocketHandler.class);

    private final Set<WebSocketSession> sesiones =
            ConcurrentHashMap.newKeySet();

    private final ObjectMapper objectMapper;

    public AuditoriaWebSocketHandler() {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
    }

    @Override
    public void afterConnectionEstablished(WebSocketSession session) {
        sesiones.add(session);
        log.info("Cliente WebSocket conectado. Sesiones activas: {}", sesiones.size());
    }

    @Override
    public void afterConnectionClosed(
            WebSocketSession session,
            CloseStatus status) {

        sesiones.remove(session);
        log.info("Cliente WebSocket desconectado. Sesiones activas: {}", sesiones.size());
    }

    public void enviarAuditoria(AuditoriaResponseDTO auditoria) {
        try {
            String mensajeJson = objectMapper.writeValueAsString(auditoria);
            enviarMensaje(mensajeJson);
        } catch (IOException e) {
            log.error("Error convirtiendo auditoría a JSON para WebSocket", e);
        }
    }

    public void enviarMensaje(String mensaje) {

        for (WebSocketSession session : sesiones) {
            if (session.isOpen()) {
                try {
                    session.sendMessage(new TextMessage(mensaje));
                } catch (IOException e) {
                    log.error("Error enviando mensaje WebSocket", e);
                }
            }
        }
    }
}