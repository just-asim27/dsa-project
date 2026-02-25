package util;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.*;
import java.io.IOException;

@WebFilter("/*")
public class BankruptcyFilter implements Filter {

    @Override
    public void doFilter(
            ServletRequest request,
            ServletResponse response,
            FilterChain chain
    ) throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        String path = req.getRequestURI();

        if (path.endsWith("/game-over.jsp") || path.endsWith("/login.jsp")) {
            chain.doFilter(request, response);
            return;
        }

        HttpSession session = req.getSession(false);

        if (session != null) {
            Boolean gameOver = (Boolean) session.getAttribute("GAME_OVER");

            if (Boolean.TRUE.equals(gameOver)) {
                session.removeAttribute("GAME_OVER"); 
                res.sendRedirect(req.getContextPath() + "/pages/game-over.jsp");
                return;
            }
        }

        chain.doFilter(request, response);
    }
}
