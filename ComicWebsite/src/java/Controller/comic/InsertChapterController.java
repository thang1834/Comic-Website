package Controller.comic;

import Controller.authentication.BaseRequireAuthenController;
import dal.ChapterDBContext;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Chapter;

public class InsertChapterController extends BaseRequireAuthenController {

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
        request.setCharacterEncoding("UTF-8");
        Chapter ch = new Chapter();
        ch.setChapterName(request.getParameter("chapterName"));
        ch.setChapterImg(request.getParameter("chapterImg"));
        ch.setChapterNo(Integer.parseInt(request.getParameter("chapterNo")));
        ch.setComicId(Integer.parseInt(request.getParameter("comicId")));

//        String[] comicId = request.getParameterValues("comicId");
//        if (comicId != null) {
//            for (String cid : comicId) {
//                Comic c = new Comic();
//                c.setComicId(Integer.parseInt(cid));
//                ch.getComicId();
//            }
//        }
        ChapterDBContext chdb = new ChapterDBContext();
        chdb.insertChapter(ch);
        response.sendRedirect("manager");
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
    protected void processGet(HttpServletRequest request, HttpServletResponse response)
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
    protected void processPost(HttpServletRequest request, HttpServletResponse response)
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
