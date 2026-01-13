package scripturesCRUD;

import java.sql.Connection;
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

    @Override
    public int add(String text) {
        return 0;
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
