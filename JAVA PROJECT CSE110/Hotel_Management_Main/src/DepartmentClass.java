import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import net.proteanit.sql.* ;

public class DepartmentClass extends JFrame implements ActionListener {

    JTable table1 ;
    JButton back ;

    DepartmentClass(){

        JLabel l1 = new JLabel( "Department" ) ;
        l1.setBounds( 180 , 20 , 100 , 20 ) ;
        add( l1 ) ;

        JLabel l2 = new JLabel( "Budget" ) ;
        l2.setBounds( 420 , 20 , 100 , 20 ) ;
        add( l2 ) ;

        table1 = new JTable() ;
        table1.setBounds( 0 , 50 , 700 , 350 ) ;
        add( table1 ) ;

        try{

            DataBaseConnectionClass connect1 = new DataBaseConnectionClass() ;
            ResultSet rs = connect1.s.executeQuery( "select * from department" ) ;

            table1.setModel( DbUtils.resultSetToTableModel( rs ) ) ;

        }catch( Exception e ){
            e.printStackTrace() ;
        }

        back = new JButton( "BACK" ) ;
        back.setBackground( Color.BLACK ) ;
        back.setForeground( Color.WHITE ) ;
        back.setBounds( 280 , 400 , 120 , 30 ) ;
        back.addActionListener( this ) ;
        add( back ) ;

        setLayout( null ) ;
        getContentPane().setBackground(Color.WHITE ) ;
        setBounds( 400 , 200 , 700 , 480 ) ;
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
        new DepartmentClass() ;
    }
}/* DepartmentClass End */
