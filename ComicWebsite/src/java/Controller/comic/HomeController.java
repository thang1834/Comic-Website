package Controller.comic;

import dal.CategoryDBContext;
import dal.ChapterDBContext;
import dal.ComicDBContext;
import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Category;
import model.Chapter;
import model.Comic;

public class HomeController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        //lay ra tat ca truyen
        ComicDBContext cdb = new ComicDBContext();
      //ArrayList<Comic> list = cdb.getAllComic();

        String page = request.getParameter("page");
        if (page == null || page.trim().length() == 0) {
            page = "1";
        }
        int pageSize = 9;
        int pageIndex = Integer.parseInt(page);
        ArrayList<Comic> list = cdb.getAllComic(pageIndex, pageSize);
        int totalRecords = cdb.getCount();
        int totalPages = (totalRecords % pageSize == 0) ? totalRecords / pageSize
                : (totalRecords / pageSize) + 1;
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("pageIndex", pageIndex);

        //lay ra so chuong truyen
        ChapterDBContext chdb = new ChapterDBContext();
        ArrayList<Chapter> listCh = chdb.getAllChapter();

        CategoryDBContext cadb = new CategoryDBContext();
        ArrayList<Category> listCa = cadb.getAllCategory();
        Comic last = cdb.getLastComic();
       
//        ViewDBContext vdb = new ViewDBContext();
//        View top3View = vdb.getTop3View();

        //b2: set data to jsp
        request.setAttribute("listComic", list);
        request.setAttribute("listChapter", listCh);
        request.setAttribute("listCategory", listCa);
//        request.setAttribute("top3View", top3View);
        request.setAttribute("p", last);
        request.getRequestDispatcher("Home.jsp").forward(request, response);
        //404 -> url
        //500 -> jsp properties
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
