//package adaptive_protection.interceptor;
//
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.web.servlet.HandlerInterceptor;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//
//import java.time.LocalDateTime;
//
//public class RequestInterceptor implements HandlerInterceptor {
//    private static final Logger logger =
//            LoggerFactory.getLogger(RequestInterceptor.class);
//
//    @Override
//    public boolean preHandle(HttpServletRequest request,
//                             HttpServletResponse response,
//                             Object handler) {
//
//        logger.info("========== Incoming Request ==========");
//        logger.info("IP Address : {}", request.getRemoteAddr());
//        logger.info("HTTP Method: {}", request.getMethod());
//        logger.info("Endpoint   : {}", request.getRequestURI());
//        logger.info("Time       : {}", LocalDateTime.now());
//        logger.info("======================================");
//        return true;
//    }
//}
package adaptive_protection.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import java.time.LocalDateTime;

@Component
public class RequestInterceptor implements HandlerInterceptor {

    private static final Logger logger =
            LoggerFactory.getLogger(RequestInterceptor.class);

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) {

        logger.info("========== Incoming Request ==========");
        logger.info("IP Address   : {}", request.getRemoteAddr());
        logger.info("HTTP Method  : {}", request.getMethod());
        logger.info("Endpoint     : {}", request.getRequestURI());
        logger.info("Time         : {}", LocalDateTime.now());
        logger.info("======================================");

        // Return true to continue processing the request
        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request,
                           HttpServletResponse response,
                           Object handler,
                           ModelAndView modelAndView) {

        logger.info("Controller execution completed for [{} {}]",
                request.getMethod(),
                request.getRequestURI());
    }

    @Override
    public void afterCompletion(HttpServletRequest request,
                                HttpServletResponse response,
                                Object handler,
                                Exception ex) {

        logger.info("Request completed");
        logger.info("Response Status : {}", response.getStatus());

        if (ex != null) {
            logger.error("Exception occurred: {}", ex.getMessage(), ex);
        }

        logger.info("======================================");
    }
}