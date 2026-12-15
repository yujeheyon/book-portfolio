package test;

import model.DBConnection;

public class DBTest 
{
    public static void main(String[] args) 
    {
        DBConnection db = new DBConnection();

        db.openDB();
        if(db.getConn() != null)
        {
            System.out.println("DB 연결 성공");
        }

        db.closeDB();
    }
}
