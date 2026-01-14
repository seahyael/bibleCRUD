package scripturesCRUD;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class BibleCRUD implements ICRUD{
    ArrayList<Bible> list;
    Scanner s;
    Connection conn;

    public BibleCRUD(Scanner s) {
        list = new ArrayList<>();
        this.s = s;
        conn = DBConnection.getConnection();
    }

    public void listAll(){
        loadData();
        for(int i = 0; i<list.size(); i++){
            System.out.println(list.get(i).toString());
        }
    }

    public void loadData(){
        list.clear();
        String selectALl = "select * from scriptures";
        Statement stmt = null;
        try {
            stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(selectALl);

            while(rs.next()){
                String book = rs.getString("book");
                int chapter = rs.getInt("chapter");
                int verse = rs.getInt("verse");
                String text = rs.getString("text");
                boolean favorite = rs.getBoolean("favorite");
                LocalDate added_at = rs.getDate("added_at").toLocalDate();

                list.add(new Bible(book, chapter, verse, text, favorite, added_at));
            }
            stmt.close();
            rs.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    public int add(String book, int chapter, int verse, String text) {
        String insert = "insert into scriptures (book, chapter, verse, text) values (?,?,?,?)";
        PreparedStatement pstmt;
        int retval = 0;
        try {
            pstmt = conn.prepareStatement(insert);
            pstmt.setString(1, book);
            pstmt.setLong(2, chapter);
            pstmt.setLong(3, verse);
            pstmt.setString(4, text);

            retval = pstmt.executeUpdate();
            pstmt.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return retval;
    }

    public void addScripture(){
        System.out.print("추가하고 싶은 말씀 책: ");
        String book = s.nextLine();
        System.out.print("장/절: ");
        int chapter = s.nextInt();
        int verse = s.nextInt();
        s.nextLine();
        System.out.print("내용");
        String text = s.nextLine();

        int result = add(book, chapter, verse, text);
        if(result == 0) System.out.println("add 실패");
    }

    @Override
    public int update(Object obj) {
        return 0;
    }

    @Override
    public int delete(Object obj) {
        return 0;
    }
}
