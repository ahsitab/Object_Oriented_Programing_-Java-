import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import net.proteanit.sql.* ;

public class AllRoomClass extends JFrame implements ActionListener {

    JTable table1 ;
    JButton back ;

    AllRoomClass(){

        JLabel l1 = new JLabel( "Room Number" ) ;
        l1.setBounds( 10 , 20 , 100 , 20 ) ;
        add( l1 ) ;

        JLabel l2 = new JLabel( "Availability" ) ;
        l2.setBounds( 120 , 20 , 100 , 20 ) ;
        add( l2 ) ;

        JLabel l3 = new JLabel( "Status" ) ;
        l3.setBounds( 230 , 20 , 100 , 20 ) ;
        add( l3 ) ;

        JLabel l4 = new JLabel( "Cost per Day" ) ;
        l4.setBounds( 312 , 20 , 100 , 20 ) ;
        add( l4 ) ;

        JLabel l5 = new JLabel( "Bed Type" ) ;
        l5.setBounds( 410 , 20 , 100 , 20 ) ;
        add( l5 ) ;

        table1 = new JTable() ;
        table1.setBounds( 0 , 40 , 500 , 400 ) ;
        add( table1 ) ;

        try{

            DataBaseConnectionClass connect1 = new DataBaseConnectionClass() ;
            ResultSet rs = connect1.s.executeQuery( "select * from room" ) ;

            table1.setModel( DbUtils.resultSetToTableModel( rs ) ) ;

        }catch( Exception e ){
            e.printStackTrace() ;
        }

        back = new JButton( "BACK" ) ;
        back.setBackground( Color.BLACK ) ;
        back.setForeground( Color.WHITE ) ;
        back.setBounds( 200 , 500 , 120 , 30 ) ;
        back.addActionListener( this ) ;
        add( back ) ;

        setLayout( null ) ;
        getContentPane().setBackground(Color.WHITE ) ;
        setBounds( 300 , 200 , 1050 , 600 ) ;
        setLocationRelativeTo( null ) ;
        setResizable( false ) ;
        setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE ) ;
        ImageIcon loginFrameIcon = new ImageIcon( ClassLoader.getSystemResource("Icons/Royal Serenity Hotel Logo Resized.png") ) ;
        setIconImage( loginFrameIcon.getImage() );
        setVisible( true ) ;

    }/* Constructor End */

    @Override
    public void actionPerformed(ActionEvent e) {

        if( e.getSource() == back ){
            setVisible( false ) ;
            new ReceptionClass() ;
        }

    }/* ActionPerfomed Method End */

    public static void main(String[] args) {
        new AllRoomClass() ;
    }
}/* AllRoomClass End */
