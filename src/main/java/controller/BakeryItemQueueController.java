package controller;

import java.io.IOException;
import java.util.Queue;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import service.BakeryItemQueueService;
import model.BakingJob;
import model.User;

@WebServlet("/BakeryItemQueueController")
public class BakeryItemQueueController extends HttpServlet {
	
    private static final long serialVersionUID = 1L;
    private BakeryItemQueueService bakeryItemQueueService;
    
    public BakeryItemQueueController() {
        super();
        bakeryItemQueueService = new BakeryItemQueueService();
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	
    		HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }
        
        String action = request.getParameter("action");

        if ("viewQueue".equals(action)) {
            handleViewQueue(request, response, user);
            return;
        }
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        if ("cancelJob".equals(action)) {

            int jobId = Integer.parseInt(request.getParameter("jobId"));
            bakeryItemQueueService.cancelBakingJob(user.getUserId(), jobId);

            response.sendRedirect(
                request.getContextPath() + "/BakeryItemQueueController?action=viewQueue"
            );
            return;
        }

        if ("completeJob".equals(action)) {

            try {
                int jobId = Integer.parseInt(request.getParameter("jobId"));
                bakeryItemQueueService.completeBakingJob(user.getUserId(), jobId);
                response.setStatus(HttpServletResponse.SC_OK);

            } catch (Exception e) {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            }

            return;
        }

    }

    private void handleViewQueue(HttpServletRequest request, HttpServletResponse response, User user)
            throws ServletException, IOException {
    	
    		HttpSession session = request.getSession(); 

        Queue<BakingJob> queue = bakeryItemQueueService.getUserQueueCopy(user.getUserId());

        Boolean watching = (Boolean) session.getAttribute("watchingQueue");

        if (queue.isEmpty() && Boolean.TRUE.equals(watching)) {
            session.removeAttribute("watchingQueue");
            response.sendRedirect(request.getContextPath() + "/BakeryShopItemController");
            return;
        }

        request.setAttribute("bakingQueue", queue);
        request.getRequestDispatcher("/pages/baking-queue.jsp").forward(request, response);
    }


}    