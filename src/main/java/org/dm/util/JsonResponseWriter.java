package org.dm.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public final class JsonResponseWriter {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private JsonResponseWriter(){}

    public static void write(HttpServletResponse response, int status, Object body) throws IOException {
        response.setContentType("application/json; charset=UTF-8");
        response.setStatus(status);
        OBJECT_MAPPER.writeValue(response.getWriter(), body);
    }
}
