package Controller.authentication;

import dal.AccountDBContext;
import dal.ComicDBContext;
import dal.FollowDBContext;
import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Account;
import model.Comic;

public class SignUpController extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        String user = request.getParameter("user");
        String pass = request.getParameter("pass");
        String displayname = request.getParameter("name");
        String re_pass = request.getParameter("repass");
        if (!pass.equals(re_pass)) {
            response.sendRedirect("Login.jsp");
        } else {
            AccountDBContext db = new AccountDBContext();
            Account account = db.checkAccountExist(user);
            if (account == null) {
                //dc signup
                db.singup(user, pass, displayname);
                ArrayList<Comic> list = new ComicDBContext().getAllComic();
                for (Comic comic : list) {
                    if (comic.getComicId() == 1) {
                        new FollowDBContext().followComic(user, comic.getComicId(), true);
                    } else {
                        new FollowDBContext().followComic(user, comic.getComicId(), false);
                    }
                }
                response.sendRedirect("home");
            } else {
                response.sendRedirect("Login.jsp");
            }
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
