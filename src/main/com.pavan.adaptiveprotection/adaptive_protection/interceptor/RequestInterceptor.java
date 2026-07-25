package adaptive_protection.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.HandlerInterceptor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;

public class RequestInterceptor implements HandlerInterceptor {
    private static final Logger logger =
            LoggerFactory.getLogger(RequestInterceptor.class);

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) {

        logger.info("========== Incoming Request ==========");
        logger.info("IP Address : {}", request.getRemoteAddr());
        logger.info("HTTP Method: {}", request.getMethod());
        logger.info("Endpoint   : {}", request.getRequestURI());
        logger.info("Time       : {}", LocalDateTime.now());
        logger.info("======================================");
        return true;
    }
}