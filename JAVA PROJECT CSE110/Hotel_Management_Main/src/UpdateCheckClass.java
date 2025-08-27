import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import net.proteanit.sql.* ;

public class UpdateCheckClass extends JFrame implements ActionListener {

    Choice ccustomer ;
    JTextField tfroom , tfname , tfcheckin , tfpaid , tfpending ;

    JButton back , check , update ;

    UpdateCheckClass(){

        JLabel text = new JLabel("Update Status") ;
        text.setFont( new Font( "Tahoma" , Font.PLAIN , 20 ) ) ;
        text.setBounds( 90 , 20 , 200 , 30 ) ;
        text.setForeground( Color.BLUE );
        add( text ) ;

        JLabel lblid = new JLabel("Customer ID") ;
        lblid.setBounds( 30 , 80 , 100 , 20 ) ;
        add( lblid ) ;

        JLabel lblroom = new JLabel("Room Number") ;
        lblroom.setBounds( 30 , 120 , 100 , 20 ) ;
        add( lblroom ) ;

        tfroom = new JTextField() ;
        tfroom.setBounds( 200 , 120 , 150 ,25 );
        add( tfroom ) ;

        JLabel lblname = new JLabel("Name") ;
        lblname.setBounds( 30 , 160 , 100 , 20 ) ;
        add( lblname ) ;

        tfname = new JTextField() ;
        tfname.setBounds( 200 , 160 , 150 ,25 );
        add( tfname ) ;

        JLabel lblchecin = new JLabel("Checkin Time") ;
        lblchecin.setBounds( 30 , 200 , 100 , 20 ) ;
        add( lblchecin ) ;

        tfcheckin = new JTextField() ;
        tfcheckin.setBounds( 200 , 200 , 150 ,25 );
        add( tfcheckin ) ;

        JLabel lblpaid = new JLabel("Amount Paid") ;
        lblpaid.setBounds( 30 , 240 , 100 , 20 ) ;
        add( lblpaid ) ;

        tfpaid = new JTextField() ;
        tfpaid.setBounds( 200 , 240 , 150 ,25 );
        add( tfpaid ) ;

        JLabel lblpending = new JLabel("Pending Amount") ;
        lblpending.setBounds( 30 , 280 , 100 , 20 ) ;
        add( lblpending ) ;

        tfpending = new JTextField() ;
        tfpending.setBounds( 200 , 280 , 150 ,25 );
        add( tfpending ) ;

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
        check.setBounds( 30 , 340 , 100 , 30 ) ;
        check.addActionListener( this ) ;
        add( check ) ;

        update = new JButton( "UPDATE" ) ;
        update.setBackground( Color.BLACK ) ;
        update.setForeground( Color.WHITE ) ;
        update.setBounds( 150 , 340 , 100 , 30 ) ;
        update.addActionListener( this ) ;
        add( update ) ;

        back = new JButton( "BACK" ) ;
        back.setBackground( Color.BLACK ) ;
        back.setForeground( Color.WHITE ) ;
        back.setBounds( 270 , 340 , 120 , 30 ) ;
        back.addActionListener( this ) ;
        add( back ) ;

        setLayout( null ) ;
        getContentPane().setBackground(Color.WHITE ) ;
        setBounds( 300 , 200 , 980 , 500 ) ;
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
                    tfname.setText( rs.getString("name") );
                    tfcheckin.setText( rs.getString("checkintime") );
                    tfpaid.setText( rs.getString("deposit") );
                }

                rs.close() ;

                ResultSet rs2 = connect2.s.executeQuery("select * from room where roomnumber = '"+tfroom.getText()+"'") ;
                while( rs2.next() ){
                    String price = rs2.getString( "price" ) ;
                    int amountPaid = Integer.parseInt( price ) - Integer.parseInt( tfpaid.getText() ) ;
                    tfpending.setText("" + amountPaid) ;
                }

                rs.close() ;
            }catch(Exception ae){
                ae.printStackTrace() ;
            }

        }else if( e.getSource() == update ){
            String number = ccustomer.getSelectedItem() ;
            String room = tfroom.getText() ;
            String name = tfname.getText() ;
            String checkin = tfcheckin.getText() ;
            String deposit = tfpaid.getText() ;

            try{
                DataBaseConnectionClass connect3 = new DataBaseConnectionClass() ;
                connect3.s.executeUpdate("update customer set room = '"+room+"' , name = '"+name+"' , checkintime = '"+checkin+"' , deposit = '"+deposit+"' where number = '"+number+"'") ;

                JOptionPane.showMessageDialog( null , "Data Update Successfully" );
                setVisible( false ) ;
                new ReceptionClass() ;
            }catch ( Exception ae ){
                ae.printStackTrace() ;
            }
        }

    }/* ActionPerfomed Method End */

    public static void main(String[] args) {
        new UpdateCheckClass() ;
    }
}/* UpdateCheckClass End */
