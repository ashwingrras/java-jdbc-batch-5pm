package org.example.jdbc;

import java.sql.*;

/*
    mysql topics:
    1. create database
    2. drop database
    3. create table
    4. drop
    5. truncate
    6. alter: rename, modify
    7. insert record on table
    8. select / data get
    9. update
    10. delete
    11. transaction: commit, rollback, savepoint
    12. keys: primary, foreign , unique
    13. joins: inner, outer, left, right, self, full
    14. union
    15. intersection
    16. where clause
    17. Wildcards: like, any, in
    18. aggregate: sum, count, min, max, avg
    19. order by: asc, desc
    20. group by
    21. data types: char, varchar, int, date, datetime, float, decimal(10,2)
    22. stored procedure
    23. constraints: null, default, auto increment, check, unique
    24. and, or, not, between, >, <
    25. having
    26. limit
    27. relations: one to one, one to many, many to many, many to one
    28. alias


    institute management system
    MySQL, Limit 1 lakh,
    Table: Student: id, name, courses[], address[], payment[]
    Postgres: 10 lakh

    Oracle: 1 core

    Hibernate ( ORM : Object Relation Mapping )
    CRUD ( create, read, update, delete )
    Student studentObj = new Student();
    studentObj.setName("aditya");
    studentObj.setMobileNo("989898");
    studentObj.save();
    save, get, update, delete, getByNameAndEmail

    // Total Student Count
    // new admission 2025: records, 1500 records: 2 seconds
    1500 hibernate stored on ram ( caching ) : 40-50 millis
 */


class MysqlConnection {
    public static void main(String args[]){
        try{

            //Deprecated, if we import latest version of mysql connected
            //Class.forName("com.mysql.jdbc.Driver");
            // with latest mysql connector
            Class.forName("com.mysql.cj.jdbc.Driver");

            // it is compulsory with older version of mysql connector
            //String jdbcUrl = "jdbc:mysql://localhost:3306/grras?useUnicode=true&characterEncoding=UTF-8";
            String jdbcUrl = "jdbc:mysql://localhost:3306/java_5_pm_db";
            Connection con=DriverManager.getConnection(jdbcUrl,"root","ashwin1234");


            Statement stmt=con.createStatement();
            //
            String fetchById = "1"; //"300 or 1 = 1";
            String selectQuery = "select * from student where id = "+fetchById; // mysql,  postgres, oracle
            ResultSet rs=stmt.executeQuery(selectQuery);
            //
            while(rs.next())
            {
                int id = rs.getInt("id");
                //System.out.println(id);
                //System.out.println(rs.getString("name"));
            }

            String sqlQuery = "select * from student where id = ?";

            PreparedStatement pstmt = con.prepareStatement(sqlQuery);
            pstmt.setString(1,"3 or 1 = 1");
            boolean executeResult = pstmt.execute();
            System.out.println("executeResult : "+executeResult);
            ResultSet resultSet = pstmt.getResultSet();

            while (resultSet.next())
            {
                System.out.println("id: " + resultSet.getInt("id"));
                System.out.println("name: " + resultSet.getString("name"));
            }
            //
            /*String insertQuery = "insert into student values (7, 1007, 'yoges','jaipur','yoges@gmail.com',91,19999.99);";
            int insertCount = stmt.executeUpdate(insertQuery);
            System.out.println("insertCount "+insertCount);*/

            /*ResultSet resultSet = stmt.executeQuery(selectQuery);
            while (resultSet.next())
            {
                System.out.println(resultSet.getString("name"));
            }
            resultSet.close();
            */


            stmt.close();

            con.close();

        }catch(Exception e){ System.out.println(e);}

    }
}
