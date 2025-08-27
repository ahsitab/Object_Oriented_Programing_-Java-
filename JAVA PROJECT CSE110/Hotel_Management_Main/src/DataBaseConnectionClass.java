import java.sql.* ;

public class DataBaseConnectionClass {

    Connection c ;
    Statement s ;

    DataBaseConnectionClass(){

        try{

            Class.forName( "com.mysql.cj.jdbc.Driver" ) ;
            c = DriverManager.getConnection( "jdbc:mysql://localhost:3306/hotelmanagementsystem" , "root" , "0123456789" ) ;
            s = c.createStatement() ;

        }catch( Exception e ){
            e.printStackTrace() ;
        }

    }/* Constructor End */

}/* DataBaseConnectionClass Class End*/
