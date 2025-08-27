import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import net.proteanit.sql.* ;

public class UpdateRoomClass extends JFrame implements ActionListener {

    Choice ccustomer ;
    JTextField tfroom , tfavailable , tfclean  ;

    JButton back , check , update ;

    UpdateRoomClass(){

        JLabel text = new JLabel("Update Room Status") ;
        text.setFont( new Font( "Tahoma" , Font.PLAIN , 25 ) ) ;
        text.setBounds( 90 , 20 , 200 , 30 ) ;
        text.setForeground( Color.BLUE );
        add( text ) ;

        JLabel lblid = new JLabel("Customer ID") ;
        lblid.setBounds( 30 , 80 , 100 , 20 ) ;
        add( lblid ) ;

        JLabel lblroom = new JLabel("Room Number") ;
        lblroom.setBounds( 30 , 130 , 100 , 20 ) ;
        add( lblroom ) ;

        tfroom = new JTextField() ;
        tfroom.setBounds( 200 , 130 , 150 ,25 );
        add( tfroom ) ;

        JLabel lblname = new JLabel("Availability") ;
        lblname.setBounds( 30 , 180 , 100 , 20 ) ;
        add( lblname ) ;

        tfavailable = new JTextField() ;
        tfavailable.setBounds( 200 , 180 , 150 ,25 );
        add( tfavailable ) ;

        JLabel lblclean = new JLabel("Cleaning Status") ;
        lblclean.setBounds( 30 , 230 , 100 , 20 ) ;
        add( lblclean ) ;

        tfclean= new JTextField() ;
        tfclean.setBounds( 200 , 230 , 150 ,25 );
        add( tfclean ) ;

        ccustomer = new Choice() ;
        ccustomer.setBounds( 200 , 80 , 150 , 25 );
        ccustomer.setFocusable( false );
        add( ccustomer ) ;

        try{

            DataBaseConnectionClass connect1 = new DataBaseConnectionClass() ;
            ResultSet rs = connect1.s.executeQuery( "select * from customer" ) ;
            while( rs.next() ){
                ccustomer.add( rs.getString("number") ) ;
            }

        }catch( Exception e ){
            e.printStackTrace() ;
        }

        check = new JButton( "CHECK" ) ;
        check.setBackground( Color.BLACK ) ;
        check.setForeground( Color.WHITE ) ;
        check.setBounds( 30 , 300 , 100 , 30 ) ;
        check.addActionListener( this ) ;
        add( check ) ;

        update = new JButton( "UPDATE" ) ;
        update.setBackground( Color.BLACK ) ;
        update.setForeground( Color.WHITE ) ;
        update.setBounds( 150 , 300 , 100 , 30 ) ;
        update.addActionListener( this ) ;
        add( update ) ;

        back = new JButton( "BACK" ) ;
        back.setBackground( Color.BLACK ) ;
        back.setForeground( Color.WHITE ) ;
        back.setBounds( 270 , 300 , 120 , 30 ) ;
        back.addActionListener( this ) ;
        add( back ) ;

        setLayout( null ) ;
        getContentPane().setBackground(Color.WHITE ) ;
        setBounds( 300 , 200 , 980 , 450 ) ;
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
        }else if( e.getSource() == check ){
            String id = ccustomer.getSelectedItem() ;
            String query = "select * from customer where number = '"+id+"'" ;
            try{

                DataBaseConnectionClass connect2 = new DataBaseConnectionClass() ;
                ResultSet rs = connect2.s.executeQuery( query ) ;
                while( rs.next() ){
                    tfroom.setText( rs.getString("room") );
                }

                rs.close() ;

                ResultSet rs2 = connect2.s.executeQuery("select * from room where roomnumber = '"+tfroom.getText()+"'") ;
                while( rs2.next() ){
                    tfavailable.setText( rs2.getString("availability") ) ;
                    tfclean.setText( rs2.getString("cleaning_status") ) ;
                }

                rs2.close() ;

            }catch(Exception ae){
                ae.printStackTrace() ;
            }

        }else if( e.getSource() == update ){
            String number = ccustomer.getSelectedItem() ;
            String room = tfroom.getText() ;
            String available = tfavailable.getText() ;
            String status = tfclean.getText() ;

            try{
                DataBaseConnectionClass connect3 = new DataBaseConnectionClass() ;
                connect3.s.executeUpdate("update room set availability = '"+available+"' , cleaning_status = '"+status+"' where roomnumber = '"+room+"'") ;

                JOptionPane.showMessageDialog( null , "Data Update Successfully" );
                setVisible( false ) ;
                new ReceptionClass() ;
            }catch ( Exception ae ){
                ae.printStackTrace() ;
            }
        }

    }/* ActionPerfomed Method End */

    public static void main(String[] args) {
        new UpdateRoomClass() ;
    }
}/* UpdateRoomClass End */
