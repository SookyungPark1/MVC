package prac.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import prac.service.BoardService;
import prac.vo.BoardVo;

@WebServlet("/board")
public class BoardController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final BoardService boardService = new BoardService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String page = request.getParameter("page");

        if (page == null || page.isEmpty()) {
            page = "main"; // [변경] 기본 페이지 지정
        }

        switch (page) {
            case "list":
                showList(request, response);
                break;
            case "detail":
                showDetail(request, response);
                break;
            default:
                showMain(request, response);
                break;
        }
    }

    private void showMain(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("message", "메인 페이지입니다.");
        forward(request, response, "/WEB-INF/views/main.jsp");
    }

    private void showList(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<BoardVo> boardList = boardService.getBoardList();

        request.setAttribute("boardList", boardList); // [변경] 목록 전달
        forward(request, response, "/WEB-INF/views/list.jsp");
    }

    private void showDetail(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int postNo = parseInt(request.getParameter("postNo"), 1); // [변경] 기본값 처리
        BoardVo board = boardService.getBoardDetail(postNo);

        request.setAttribute("board", board); // [변경] 상세 전달
        forward(request, response, "/WEB-INF/views/detail.jsp");
    }

    private int parseInt(String value, int defaultValue) {
        try {
            return Integer.parseInt(value);
        } catch (Exception e) {
            return defaultValue;
        }
    }

    private void forward(HttpServletRequest request, HttpServletResponse response, String path)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher(path);
        dispatcher.forward(request, response);
    }
}