package prac.mapper;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import prac.common.DBUtil;
import prac.vo.BoardVo;

public class BoardMapper {

    public List<BoardVo> selectBoardList() {
        List<BoardVo> boardList = new ArrayList<>();

        String sql = ""
                + "SELECT post_no, title, content, reg_date "
                + "FROM board "
                + "ORDER BY post_no DESC";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                BoardVo board = new BoardVo();
                board.setPostNo(rs.getInt("post_no"));
                board.setTitle(rs.getString("title"));
                board.setContent(rs.getString("content"));
                board.setRegDate(String.valueOf(rs.getTimestamp("reg_date")));

                boardList.add(board);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return boardList;
    }

    public BoardVo selectBoardDetail(int postNo) {
        BoardVo board = null;

        String sql = ""
                + "SELECT post_no, title, content, reg_date "
                + "FROM board "
                + "WHERE post_no = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, postNo);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    board = new BoardVo();
                    board.setPostNo(rs.getInt("post_no"));
                    board.setTitle(rs.getString("title"));
                    board.setContent(rs.getString("content"));
                    board.setRegDate(String.valueOf(rs.getTimestamp("reg_date")));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return board;
    }
    
    

}