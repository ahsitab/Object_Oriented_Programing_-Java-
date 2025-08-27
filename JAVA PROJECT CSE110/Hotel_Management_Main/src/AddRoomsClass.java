import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddRoomsClass extends JFrame implements ActionListener {

    JButton addBt , cancleBt ;
    JTextField tfroom , tfprice ;
    JComboBox availablecombo , cleancombo , bedcombo ;

    AddRoomsClass(){

        JLabel heading = new JLabel( "ADD ROOMS" ) ;
        heading.setFont( new Font( "Tahoma" , Font.BOLD , 18 ) ) ;
        heading.setBounds( 150 , 20 , 200 , 20 ) ;
        add( heading ) ;

        JLabel lblroomno = new JLabel( "Room Number" ) ;
        lblroomno.setFont( new Font( "Tahoma" , Font.PLAIN , 18 ) ) ;
        lblroomno.setBounds( 60 , 80 , 120 , 30 ) ;
        add( lblroomno ) ;

        tfroom = new JTextField() ;
        tfroom.setBounds( 200 , 80 , 150 , 30 ) ;
        add( tfroom ) ;

        JLabel lblavailable = new JLabel( "Available" ) ;
        lblavailable.setFont( new Font( "Tahoma" , Font.PLAIN , 18 ) ) ;
        lblavailable.setBounds( 60 , 130 , 120 , 30 ) ;
        add( lblavailable ) ;

        String availableOptions[] = { "Available" , "Occupied" } ;
        availablecombo = new JComboBox( availableOptions ) ;
        availablecombo.setBounds( 200 , 130 , 150 , 30 ) ;
        availablecombo.setBackground( Color.WHITE ) ;
        add( availablecombo ) ;

        JLabel lblclean = new JLabel( "Clean Status" ) ;
        lblclean.setFont( new Font( "Tahoma" , Font.PLAIN , 18 ) ) ;
        lblclean.setBounds( 60 , 180 , 120 , 30 ) ;
        add( lblclean ) ;

        String cleanOptions[] = { "Cleaned" , "Dirty" } ;
        cleancombo = new JComboBox( cleanOptions ) ;
        cleancombo.setBounds( 200 , 180 , 150 , 30 ) ;
        cleancombo.setBackground( Color.WHITE ) ;
        add( cleancombo ) ;

        JLabel lblprice = new JLabel( "Price" ) ;
        lblprice.setFont( new Font( "Tahoma" , Font.PLAIN , 18 ) ) ;
        lblprice.setBounds( 60 , 230 , 120 , 30 ) ;
        add( lblprice ) ;

        tfprice = new JTextField() ;
        tfprice.setBounds( 200 , 230 , 150 , 30 ) ;
        add( tfprice ) ;

        JLabel lbltype = new JLabel( "Bed Type" ) ;
        lbltype.setFont( new Font( "Tahoma" , Font.PLAIN , 18 ) ) ;
        lbltype.setBounds( 60 , 280 , 120 , 30 ) ;
        add( lbltype ) ;

        String bedOptions[] = { "Single Bed" , "Double Bed" , "Delux" , "Suit" } ;
        bedcombo = new JComboBox( bedOptions ) ;
        bedcombo.setBounds( 200 , 280 , 150 , 30 ) ;
        bedcombo.setBackground( Color.WHITE ) ;
        add( bedcombo ) ;

        addBt = new JButton( "Add Room" ) ;
        addBt.setForeground( Color.WHITE ) ;
        addBt.setBackground( Color.BLACK ) ;
        addBt.setBounds( 60 , 350 , 130 , 30 ) ;
        addBt.addActionListener( this ) ;
        add( addBt ) ;

        cancleBt = new JButton( "Cancle" ) ;
        cancleBt.setForeground( Color.WHITE ) ;
        cancleBt.setBackground( Color.BLACK ) ;
        cancleBt.setBounds( 220 , 350 , 130 , 30 ) ;
        cancleBt.addActionListener( this ) ;
        add( cancleBt ) ;

        ImageIcon i1 = new ImageIcon( ClassLoader.getSystemResource("Icons/AddRoomIcon.png") ) ;
        JLabel image = new JLabel( i1 ) ;
        image.setBounds( 400 , 65  , 500 , 300 ) ;
        add( image ) ;

        setLayout( null ) ;
        getContentPane().setBackground(Color.WHITE ) ;
        setBounds( 330 , 200 , 940 , 470 ) ;
        setLocationRelativeTo( null ) ;
        setResizable( false ) ;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE ) ;
        ImageIcon loginFrameIcon = new ImageIcon( ClassLoader.getSystemResource("Icons/Royal Serenity Hotel Logo Resized.png") ) ;
        setIconImage( loginFrameIcon.getImage() );
        setVisible( true ) ;

    }/* Constructor End */

    @Override
    public void actionPerformed(ActionEvent e) {

        if( e.getSource() == addBt ){

            String roomnumber = tfroom.getText() ;
            String availability = (String)availablecombo.getSelectedItem() ;
            String status = (String)cleancombo.getSelectedItem() ;
            String price = tfprice.getText() ;
            String type = (String)bedcombo.getSelectedItem() ;

            try{

                DataBaseConnectionClass connection1 = new DataBaseConnectionClass() ;
                String str = "insert into room values ('"+roomnumber+"' , '"+availability+"' , '"+status+"' , '"+price+"' , '"+type+"')" ;
                connection1.s.executeUpdate( str ) ;

                JOptionPane.showMessageDialog( null , "NEW ROOM ADDED SUCCESSFULLY" ) ;
            }catch( Exception ae ){
                ae.printStackTrace() ;
            }

        }else{
            setVisible( false ) ;
        }

    }

    public static void main(String[] args) {
        new AddRoomsClass() ;
    }
}/* AddRoomsClass Class End */
