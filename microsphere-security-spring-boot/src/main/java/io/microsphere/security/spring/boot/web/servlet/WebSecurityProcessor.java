package io.microsphere.security.spring.boot.web.servlet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Web Security Processor
 *
 * @author <a href="mailto:mercyblitz@gmail.com">Mercy</a>
 * @since 1.0.0
 */
public interface WebSecurityProcessor {

    /**
     * Process the request and response
     *
     * @param request  {@link HttpServletRequest}
     * @param response {@link HttpServletResponse}
     * @throws IOException      if an I/O error occurs
     * @throws ServletException if a servlet error occurs
     */
    void process(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException;
}
