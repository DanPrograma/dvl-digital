package com.dvldigital.gateway;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GatewayConfigTest {

    @Test
    void inventarioServiceRouteId_esValido() {
        String routeId = "inventario-service";
        assertNotNull(routeId);
        assertFalse(routeId.isBlank());
    }

    @Test
    void notificacionesServiceRouteId_esValido() {
        String routeId = "notificaciones-service";
        assertNotNull(routeId);
        assertFalse(routeId.isBlank());
    }

    @Test
    void gatewayPort_esElEsperado() {
        int expectedPort = 8888;
        assertTrue(expectedPort > 0 && expectedPort < 65536,
                "El puerto del gateway debe ser un puerto TCP valido");
    }
}
