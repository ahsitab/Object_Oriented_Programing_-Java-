import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DashBoard extends JFrame implements ActionListener {

    JMenuItem reception , addemployee , addrooms ;

    DashBoard(){

        setBounds( 0 , 0 , 1600 , 900 ) ;
        setLayout( null ) ;
        setLocationRelativeTo( null ) ;
        setResizable( false ) ;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE ) ;
        setTitle("HOTEL ROYAL SERENITY - Hotel Management System - Dash Board") ;
        ImageIcon loginFrameIcon = new ImageIcon( ClassLoader.getSystemResource("Icons/Royal Serenity Hotel Logo Resized.png") ) ;
        setIconImage( loginFrameIcon.getImage() );
        getContentPane().setBackground( Color.DARK_GRAY );


        JLabel text = new JLabel("WELCOME TO ROYAL SERENITY") ;
        text.setBounds( 480, 80 , 1000 , 50 ) ;
        text.setForeground( Color.WHITE );
        text.setFont( new Font( "Thoma" , Font.BOLD , 40 ) ) ;
        add( text ) ;

        JMenuBar mb = new JMenuBar() ;
        mb.setBounds( 0 , 0 , 1600 , 50 );
        add( mb ) ;

        /*  Hotel Management MENU SECTION   */
        JMenu hotel = new JMenu( "Hotel Management" ) ;
        hotel.setForeground( Color.BLACK ) ;
        mb.add( hotel ) ;

        reception = new JMenuItem( "Reception" ) ;
        reception.addActionListener( this ) ;
        hotel.add( reception ) ;
        /*  Hotel Management MENU SECTION   */

        /*  ADMIN MENU SECTION   */
        JMenu admin = new JMenu( "Admin" ) ;
        admin.setForeground( Color.BLACK ) ;
        mb.add( admin ) ;

        addemployee = new JMenuItem( "Add Employee" ) ;
        addemployee.addActionListener( this ) ;
        admin.add( addemployee ) ;

        addrooms = new JMenuItem( "Add Rooms" ) ;
        addrooms.addActionListener( this ) ;
        admin.add( addrooms ) ;

        /*  ADMIN MENU SECTION   */

        setVisible( true ) ;
    }/* Constructor End */

    @Override
    public void actionPerformed(ActionEvent e) {

        if( e.getActionCommand().equals("Add Employee") ){
            new AddEmployeeClass() ;
        }else if( e.getActionCommand().equals("Add Rooms") ){
            new AddRoomsClass() ;
        } else if( e.getActionCommand().equals("Reception") ){
            setVisible( false );
            new ReceptionClass() ;
        }

    }

    public static void main(String[] args) {
        new DashBoard() ;
    }

}/* DashBoard Class End */
