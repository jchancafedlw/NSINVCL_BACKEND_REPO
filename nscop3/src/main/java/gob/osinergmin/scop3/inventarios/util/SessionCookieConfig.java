//package gob.osinergmin.scop3.inventarios.util;
//
//import jakarta.servlet.*;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.stereotype.Component;
//
//import java.io.IOException;
//import java.util.Collection;
//
//@Component
//public class SessionCookieConfig implements Filter {
//    @Override
//    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
//            throws IOException, ServletException {
//
//        chain.doFilter(request, response);
//
//        if (response instanceof HttpServletResponse httpResponse) {
//            Collection<String> headers = httpResponse.getHeaders("Set-Cookie");
//            boolean firstHeader = true;
//            for (String header : headers) {
//                if (header.contains("JSESSIONID")) {
//                    String updatedHeader = header + "; SameSite=None; Secure";
//                    if (firstHeader) {
//                        httpResponse.setHeader("Set-Cookie", updatedHeader);
//                        firstHeader = false;
//                    } else {
//                        httpResponse.addHeader("Set-Cookie", updatedHeader);
//                    }
//                } else {
//                    if (firstHeader) {
//                        httpResponse.setHeader("Set-Cookie", header);
//                        firstHeader = false;
//                    } else {
//                        httpResponse.addHeader("Set-Cookie", header);
//                    }
//                }
//            }
//        }
//    }
//}
//
