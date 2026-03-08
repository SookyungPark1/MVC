package prac.vo;

public class BoardVo {

    private int postNo;
    private String title;
    private String content;
    private String regDate; // [변경] 등록일 추가

    public BoardVo() {
    }

    public BoardVo(int postNo, String title, String content, String regDate) {
        this.postNo = postNo;
        this.title = title;
        this.content = content;
        this.regDate = regDate;
    }

    public int getPostNo() {
        return postNo;
    }

    public void setPostNo(int postNo) {
        this.postNo = postNo;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getRegDate() {
        return regDate;
    }

    public void setRegDate(String regDate) {
        this.regDate = regDate;
    }
}