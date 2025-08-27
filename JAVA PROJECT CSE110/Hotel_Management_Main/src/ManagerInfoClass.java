import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import net.proteanit.sql.* ;

public class ManagerInfoClass extends JFrame implements ActionListener {

    JTable table1 ;
    JButton back ;

    ManagerInfoClass(){

        JLabel l1 = new JLabel( "Name" ) ;
        l1.setBounds( 40 , 20 , 100 , 20 ) ;
        add( l1 ) ;

        JLabel l2 = new JLabel( "Age" ) ;
        l2.setBounds( 170 , 20 , 100 , 20 ) ;
        add( l2 ) ;

        JLabel l3 = new JLabel( "Gender" ) ;
        l3.setBounds( 290 , 20 , 100 , 20 ) ;
        add( l3 ) ;

        JLabel l4 = new JLabel( "Job" ) ;
        l4.setBounds( 400 , 20 , 100 , 20 ) ;
        add( l4 ) ;

        JLabel l5 = new JLabel( "Salary" ) ;
        l5.setBounds( 540 , 20 , 100 , 20 ) ;
        add( l5 ) ;

        JLabel l6 = new JLabel( "Phone" ) ;
        l6.setBounds( 670 , 20 , 100 , 20 ) ;
        add( l6 ) ;

        JLabel l7 = new JLabel( "E-Mail" ) ;
        l7.setBounds( 790 , 20 , 100 , 20 ) ;
        add( l7 ) ;

        JLabel l8 = new JLabel( "Nid" ) ;
        l8.setBounds( 910 , 20 , 100 , 20 ) ;
        add( l8 ) ;

        table1 = new JTable() ;
        table1.setBounds( 0 , 40 , 1000 , 400 ) ;
        add( table1 ) ;

        try{

            DataBaseConnectionClass connect1 = new DataBaseConnectionClass() ;
            ResultSet rs = connect1.s.executeQuery( "select * from employee where job = 'Manager'" ) ;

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
        new ManagerInfoClass() ;
    }
}/* ManagerInfoClass End */
