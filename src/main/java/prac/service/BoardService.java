package prac.service;

import java.util.List;

import prac.mapper.BoardMapper;
import prac.vo.BoardVo;

public class BoardService {

    private final BoardMapper boardMapper = new BoardMapper();

    public List<BoardVo> getBoardList() {
        return boardMapper.selectBoardList();
    }

    public BoardVo getBoardDetail(int postNo) {
        return boardMapper.selectBoardDetail(postNo);
    }
}