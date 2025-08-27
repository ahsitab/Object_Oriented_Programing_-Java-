import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import net.proteanit.sql.* ;

public class CustomerInfoClass extends JFrame implements ActionListener {

    JTable table1 ;
    JButton back ;

    CustomerInfoClass(){

        JLabel l1 = new JLabel( "Document Type" ) ;
        l1.setBounds( 10 , 20 , 100 , 20 ) ;
        add( l1 ) ;

        JLabel l2 = new JLabel( "Number" ) ;
        l2.setBounds( 160 , 20 , 100 , 20 ) ;
        add( l2 ) ;

        JLabel l3 = new JLabel( "Name" ) ;
        l3.setBounds( 290 , 20 , 100 , 20 ) ;
        add( l3 ) ;

        JLabel l4 = new JLabel( "Gender" ) ;
        l4.setBounds( 410 , 20 , 100 , 20 ) ;
        add( l4 ) ;

        JLabel l5 = new JLabel( "Country" ) ;
        l5.setBounds( 510 , 20 , 100 , 20 ) ;
        add( l5 ) ;

        JLabel l6 = new JLabel( "Room Number" ) ;
        l6.setBounds( 640 , 20 , 100 , 20 ) ;
        add( l6 ) ;

        JLabel l7 = new JLabel( "Check-In Time" ) ;
        l7.setBounds( 760 , 20 , 100 , 20 ) ;
        add( l7 ) ;

        JLabel l8 = new JLabel( "Deposit" ) ;
        l8.setBounds( 900 , 20 , 100 , 20 ) ;
        add( l8 ) ;

        table1 = new JTable() ;
        table1.setBounds( 0 , 40 , 1000 , 400 ) ;
        add( table1 ) ;

        try{

            DataBaseConnectionClass connect1 = new DataBaseConnectionClass() ;
            ResultSet rs = connect1.s.executeQuery( "select * from customer" ) ;

            table1.setModel( DbUtils.resultSetToTableModel( rs ) ) ;

        }catch( Exception e ){
            e.printStackTrace() ;
        }

        back = new JButton( "BACK" ) ;
        back.setBackground( Color.BLACK ) ;
        back.setForeground( Color.WHITE ) ;
        back.setBounds( 420 , 500 , 120 , 30 ) ;
        back.addActionListener( this ) ;
        add( back ) ;

        setLayout( null ) ;
        getContentPane().setBackground(Color.WHITE ) ;
        setBounds( 300 , 200 , 1000 , 600 ) ;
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
        new CustomerInfoClass() ;
    }
}/* CustomerInfoClass End */
