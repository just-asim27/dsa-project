package util;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

@WebFilter("/*")
public class QueueWatchDisarmFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpSession session = req.getSession(false);

        if (session != null) {
            String uri = req.getRequestURI();

            boolean isQueuePage =
                    uri.contains("baking-queue.jsp") ||
                    uri.contains("BakeryItemQueueController");

            if (!isQueuePage) {
                session.removeAttribute("watchingQueue");
            }
        }

        chain.doFilter(request, response);
    }
}