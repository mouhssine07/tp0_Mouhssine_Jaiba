package ma.emsi.mouhssine.tp0_mouhssine_jaiba.filters;


import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;

import java.io.IOException;

@WebFilter("/*")
public class EncodingFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        request.setCharacterEncoding("UTF-8");
        // response.setCharacterEncoding("UTF-8"); // optionnel
        chain.doFilter(request, response);
    }
}