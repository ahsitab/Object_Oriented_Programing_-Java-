import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ReceptionClass extends JFrame implements ActionListener {

    JButton newCustomer , rooms , department , allEmployee , customers , managerInfo , checkout , update , roomStatus , searchRoom , logout ;

    ReceptionClass(){

        newCustomer = new JButton( "NEW CUSTOMER FORM" ) ;
        newCustomer.setBounds( 10 , 35 , 200 , 30 ) ;
        newCustomer.setBackground( Color.BLACK ) ;
        newCustomer.setForeground( Color.WHITE ) ;
        newCustomer.addActionListener( this ) ;
        add( newCustomer ) ;

        rooms = new JButton( "ROOMS" ) ;
        rooms.setBounds( 10 , 75 , 200 , 30 ) ;
        rooms.setBackground( Color.BLACK ) ;
        rooms.setForeground( Color.WHITE ) ;
        rooms.addActionListener( this ) ;
        add( rooms ) ;

        department = new JButton( "DEPARTMENT" ) ;
        department.setBounds( 10 , 115 , 200 , 30 ) ;
        department.setBackground( Color.BLACK ) ;
        department.setForeground( Color.WHITE ) ;
        department.addActionListener( this ) ;
        add( department ) ;

        allEmployee = new JButton( "ALL EMPLOYEE" ) ;
        allEmployee.setBounds( 10 , 155 , 200 , 30 ) ;
        allEmployee.setBackground( Color.BLACK ) ;
        allEmployee.setForeground( Color.WHITE ) ;
        allEmployee.addActionListener( this ) ;
        add( allEmployee ) ;

        customers = new JButton( "CUSTOMER INFO" ) ;
        customers.setBounds( 10 , 195 , 200 , 30 ) ;
        customers.setBackground( Color.BLACK ) ;
        customers.setForeground( Color.WHITE ) ;
        customers.addActionListener( this ) ;
        add( customers ) ;

        managerInfo = new JButton( "MANAGER INFO" ) ;
        managerInfo.setBounds( 10 , 235 , 200 , 30 ) ;
        managerInfo.setBackground( Color.BLACK ) ;
        managerInfo.setForeground( Color.WHITE ) ;
        managerInfo.addActionListener( this ) ;
        add( managerInfo ) ;

        checkout = new JButton( "CHECKOUT" ) ;
        checkout.setBounds( 10 , 275 , 200 , 30 ) ;
        checkout.setBackground( Color.BLACK ) ;
        checkout.setForeground( Color.WHITE ) ;
        add( checkout ) ;

        update = new JButton( "UPDATE STATUS" ) ;
        update.setBounds( 10 , 315 , 200 , 30 ) ;
        update.setBackground( Color.BLACK ) ;
        update.setForeground( Color.WHITE ) ;
        update.addActionListener( this ) ;
        add( update ) ;

        roomStatus = new JButton( "UPDATE ROOM STATUS" ) ;
        roomStatus.setBounds( 10 , 355 , 200 , 30 ) ;
        roomStatus.setBackground( Color.BLACK ) ;
        roomStatus.setForeground( Color.WHITE ) ;
        roomStatus.addActionListener( this ) ;
        add( roomStatus ) ;

        searchRoom = new JButton( "SEARCH ROOM" ) ;
        searchRoom.setBounds( 10 , 395 , 200 , 30 ) ;
        searchRoom.setBackground( Color.BLACK ) ;
        searchRoom.setForeground( Color.WHITE ) ;
        searchRoom.addActionListener( this ) ;
        add( searchRoom ) ;

        logout = new JButton( "LOGOUT" ) ;
        logout.setBounds( 10 , 435 , 200 , 30 ) ;
        logout.setBackground( Color.BLACK ) ;
        logout.setForeground( Color.WHITE ) ;
        logout.addActionListener( this ) ;
        add( logout ) ;

        ImageIcon i1 = new ImageIcon( ClassLoader.getSystemResource("Icons/ReceptionIcon.jpg") ) ;
        JLabel image = new JLabel( i1 ) ;
        image.setBounds( 220 , 35  , 800 , 450 ) ;
        add( image ) ;

        setLayout( null ) ;
        getContentPane().setBackground(Color.WHITE ) ;
        setBounds( 350 , 200 , 800 , 570 ) ;
        setLocationRelativeTo( null ) ;
        setResizable( false ) ;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE ) ;
        ImageIcon loginFrameIcon = new ImageIcon( ClassLoader.getSystemResource("Icons/Royal Serenity Hotel Logo Resized.png") ) ;
        setIconImage( loginFrameIcon.getImage() );
        setVisible( true ) ;

    }/* Constructor End */

    @Override
    public void actionPerformed(ActionEvent e) {

        if( e.getSource() == newCustomer ){
            setVisible( false ) ;
            new AddCustomerClass() ;
        }else if( e.getSource() == rooms ){
            setVisible( false ) ;
            new AllRoomClass() ;
        }else if( e.getSource() == department ){
            setVisible( false ) ;
            new DepartmentClass() ;
        }else if( e.getSource() == allEmployee ){
            setVisible( false ) ;
            new EmployeeInfoClass() ;
        }else if( e.getSource() == managerInfo ){
            setVisible( false ) ;
            new ManagerInfoClass() ;
        }else if( e.getSource() == customers ){
            setVisible( false ) ;
            new CustomerInfoClass() ;
        }else if( e.getSource() == searchRoom ){
            setVisible( false ) ;
            new SearchRoomClass() ;
        }else if( e.getSource() == update ){
            setVisible( false ) ;
            new UpdateCheckClass() ;
        }else if( e.getSource() == roomStatus ){
            setVisible( false ) ;
            new UpdateRoomClass() ;
        }else if( e.getSource() == logout ){
            setVisible( false ) ;
            new Login() ;
        }else if( e.getSource() == checkout ){
            setVisible( false ) ;
            new CheckOutClass() ;
        }

    }

    public static void main(String[] args) {
        new ReceptionClass() ;
    }
}/* ReceptionClass End */
