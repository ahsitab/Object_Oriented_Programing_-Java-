import java.sql.* ;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date ;

public class AddCustomerClass extends JFrame implements ActionListener {

    JComboBox comboid ;
    JTextField tfnumber , tfname , tfcountry , tfdeposit ;
    JRadioButton rbmale , rbfemale ;
    Choice croom ;
    JLabel lblcheckintime ;
    JButton addBt , back ;

    AddCustomerClass(){

        JLabel text = new JLabel("NEW CUSTOMER FORM") ;
        text.setBounds( 100 , 20 , 300 , 30 ) ;
        text.setFont( new Font( "Tahoma" , Font.BOLD , 20 ) );
        add( text ) ;

        JLabel lblid = new JLabel("ID") ;
        lblid.setBounds( 35 , 80 , 100 , 20 ) ;
        lblid.setFont( new Font( "Tahoma" , Font.PLAIN , 20 ) );
        add( lblid ) ;

        String options[] = { "Passport" , "NID" , "Driving License" } ;
        comboid = new JComboBox( options ) ;
        comboid.setBounds( 200 , 80 , 150 , 25 ) ;
        comboid.setBackground( Color.WHITE ) ;
        add( comboid ) ;

        JLabel lblnumber = new JLabel("NUMBER") ;
        lblnumber.setBounds( 35 , 120 , 100 , 20 ) ;
        lblnumber.setFont( new Font( "Tahoma" , Font.PLAIN , 20 ) );
        add( lblnumber ) ;

        tfnumber = new JTextField() ;
        tfnumber.setBounds( 200 , 120 , 150 , 25 ) ;
        add( tfnumber ) ;

        JLabel lblname = new JLabel("NAME") ;
        lblname.setBounds( 35 , 160 , 100 , 20 ) ;
        lblname.setFont( new Font( "Tahoma" , Font.PLAIN , 20 ) );
        add( lblname ) ;

        tfname = new JTextField() ;
        tfname.setBounds( 200 , 160 , 150 , 25 ) ;
        add( tfname ) ;

        JLabel lblgender = new JLabel( "GENDER" ) ;
        lblgender.setBounds( 35 , 200 , 100 , 20 ) ;
        lblgender.setFont( new Font( "Tahoma" , Font.PLAIN , 20 ) );
        add( lblgender ) ;

        rbmale = new JRadioButton( "Male" ) ;
        rbmale.setBounds( 200 , 200 , 60 , 25 ) ;
        rbmale.setFont( new Font( "Tahoma" , Font.PLAIN , 13 ) ) ;
        rbmale.setBackground( Color.WHITE ) ;
        add(rbmale) ;

        rbfemale = new JRadioButton( "Female" ) ;
        rbfemale.setBounds( 270 , 200 , 100 , 25 ) ;
        rbfemale.setFont( new Font( "Tahoma" , Font.PLAIN , 13 ) ) ;
        rbfemale.setBackground( Color.WHITE ) ;
        add(rbfemale) ;

        JLabel lblcountry = new JLabel("COUNTRY") ;
        lblcountry.setBounds( 35 , 240 , 100 , 20 ) ;
        lblcountry.setFont( new Font( "Tahoma" , Font.PLAIN , 20 ) );
        add( lblcountry ) ;

        tfcountry = new JTextField() ;
        tfcountry.setBounds( 200 , 240 , 150 , 25 ) ;
        add( tfcountry ) ;

        JLabel lblroom = new JLabel("ROOM NO") ;
        lblroom.setBounds( 35 , 280 , 100 , 20 ) ;
        lblroom.setFont( new Font( "Tahoma" , Font.PLAIN , 20 ) );
        add( lblroom ) ;

        croom = new Choice() ;
        croom.setBounds( 200 , 280 , 150 , 25 ) ;
        add( croom ) ;

        try {

            DataBaseConnectionClass connect1 = new DataBaseConnectionClass() ;
            String query = "select * from room where availability = 'Available'" ;
            ResultSet rs = connect1.s.executeQuery( query );
            while( rs.next() ){
                croom.add( rs.getString("roomnumber") ) ;
            }

        }catch( Exception e ){
            e.printStackTrace() ;
        }

        JLabel lbltime = new JLabel("CHECK-IN") ;
        lbltime.setBounds( 35 , 320 , 100 , 20 ) ;
        lbltime.setFont( new Font( "Tahoma" , Font.PLAIN , 20 ) );
        add( lbltime ) ;

        Date date = new Date() ;

        lblcheckintime = new JLabel( ""  +date ) ;
        lblcheckintime.setBounds( 200 , 320 , 150 , 25 ) ;
        lblcheckintime.setFont( new Font( "Tahoma" , Font.PLAIN , 12 ) );
        add( lblcheckintime ) ;

        JLabel lbldeposit = new JLabel("DEPOSIT") ;
        lbldeposit.setBounds( 35 , 360 , 100 , 20 ) ;
        lbldeposit.setFont( new Font( "Tahoma" , Font.PLAIN , 20 ) );
        add(lbldeposit) ;

        tfdeposit = new JTextField() ;
        tfdeposit.setBounds( 200 , 360 , 150 , 25 ) ;
        add( tfdeposit ) ;

        addBt = new JButton( "ADD" ) ;
        addBt.setBackground( Color.BLACK ) ;
        addBt.setForeground( Color.WHITE ) ;
        addBt.setBounds( 50 , 410 , 120 , 30 ) ;
        addBt.addActionListener( this ) ;
        add( addBt ) ;

        back = new JButton( "BACK" ) ;
        back.setBackground( Color.BLACK ) ;
        back.setForeground( Color.WHITE ) ;
        back.setBounds( 200 , 410 , 120 , 30 ) ;
        back.addActionListener( this ) ;
        add( back ) ;

        setLayout( null ) ;
        getContentPane().setBackground(Color.WHITE ) ;
        setBounds( 350 , 200 , 800 , 550 ) ;
        setLocationRelativeTo( null ) ;
        setResizable( false ) ;
        setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE ) ;
        ImageIcon loginFrameIcon = new ImageIcon( ClassLoader.getSystemResource("Icons/Royal Serenity Hotel Logo Resized.png") ) ;
        setIconImage( loginFrameIcon.getImage() );
        setVisible( true ) ;

    }/* Constructor End */

    @Override
    public void actionPerformed(ActionEvent e) {

        if( e.getSource() == addBt ){
            String id = (String) comboid.getSelectedItem() ;
            String number = tfnumber.getText() ;
            String name = tfname.getText() ;
            String gender = null ;

            if( rbmale.isSelected() ){
                gender = "Male" ;
            }else{
                gender = "Female" ;
            }

            String country = tfcountry.getText() ;
            String room = croom.getSelectedItem() ;
            String time = lblcheckintime.getText() ;
            String deposit = tfdeposit.getText() ;

            try{
                String query = "insert into customer values ('"+id+"','"+number+"','"+name+"','"+gender+"','"+country+"','"+room+"','"+time+"','"+deposit+"')" ;
                String query2 = "update room set availability = 'Occupied' where roomnumber = '"+room+"'" ;

                DataBaseConnectionClass connect2 = new DataBaseConnectionClass() ;
                connect2.s.executeUpdate( query ) ;
                connect2.s.executeUpdate( query2 ) ;

                JOptionPane.showMessageDialog( null , "New Customer Added Successfully" ) ;

                setVisible( false ) ;
                new ReceptionClass() ;

            }catch( Exception ae ){
                ae.printStackTrace() ;
            }

        }else if( e.getSource() == back ){
            setVisible( false ) ;
            new ReceptionClass() ;
        }

    }/* ActionPerfomed Method End */

    public static void main(String[] args) {
        new AddCustomerClass() ;
    }
}/* AddCustomerClass Class End */
