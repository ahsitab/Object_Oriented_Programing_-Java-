import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import net.proteanit.sql.* ;

public class SearchRoomClass extends JFrame implements ActionListener {

    JTable table1 ;
    JButton back , submit ;
    JComboBox bedType ;
    JCheckBox availability ;

    SearchRoomClass(){

        JLabel text = new JLabel("Search For Room") ;
        text.setFont( new Font( "Tahoma" , Font.PLAIN , 20 ) ) ;
        text.setBounds( 400 , 30 , 200 , 30 ) ;
        add( text ) ;

        JLabel lblbed = new JLabel("Bed Type") ;
        lblbed.setBounds( 50 , 100 , 100 , 20 ) ;
        add( lblbed ) ;

        bedType = new JComboBox( new String[]{ "Single Bed" , "Double Bed" , "Delux" , "Suit" } ) ;
        bedType.setBounds( 150 , 100 , 150 , 25 ) ;
        bedType.setBackground( Color.WHITE ) ;
        add( bedType ) ;

        availability = new JCheckBox( "Only Display Available" ) ;
        availability.setBounds( 650 , 100 , 150 , 25 ) ;
        availability.setBackground( Color.WHITE ) ;
        add( availability ) ;

        JLabel l1 = new JLabel( "Room Number" ) ;
        l1.setBounds( 50 , 160 , 100 , 20 ) ;
        add( l1 ) ;

        JLabel l2 = new JLabel( "Availability" ) ;
        l2.setBounds( 270 , 160 , 100 , 20 ) ;
        add( l2 ) ;

        JLabel l3 = new JLabel( "Status" ) ;
        l3.setBounds( 450 , 160 , 100 , 20 ) ;
        add( l3 ) ;

        JLabel l4 = new JLabel( "Cost per Day" ) ;
        l4.setBounds( 670 , 160 , 100 , 20 ) ;
        add( l4 ) ;

        JLabel l5 = new JLabel( "Bed Type" ) ;
        l5.setBounds( 870 , 160 , 100 , 20 ) ;
        add( l5 ) ;

        table1 = new JTable() ;
        table1.setBounds( 0 , 200 , 1000 , 300 ) ;
        add( table1 ) ;

        try{

            DataBaseConnectionClass connect1 = new DataBaseConnectionClass() ;
            ResultSet rs = connect1.s.executeQuery( "select * from room" ) ;

            table1.setModel( DbUtils.resultSetToTableModel( rs ) ) ;

        }catch( Exception e ){
            e.printStackTrace() ;
        }

        submit = new JButton( "SUBMIT" ) ;
        submit.setBackground( Color.BLACK ) ;
        submit.setForeground( Color.WHITE ) ;
        submit.setBounds( 300 , 520 , 120 , 30 ) ;
        submit.addActionListener( this ) ;
        add( submit ) ;

        back = new JButton( "BACK" ) ;
        back.setBackground( Color.BLACK ) ;
        back.setForeground( Color.WHITE ) ;
        back.setBounds( 500 , 520 , 120 , 30 ) ;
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
        }else if( e.getSource() == submit ){

            try{

                String query1 = "select * from room where bed_type = '"+bedType.getSelectedItem()+"'" ;
                String query2 = "select * from room where availability = 'Available' AND bed_type = '"+bedType.getSelectedItem()+"'" ;

                DataBaseConnectionClass connect2 = new DataBaseConnectionClass() ;
                ResultSet rs ;
                if( availability.isSelected() ){
                    rs = connect2.s.executeQuery( query2 ) ;
                }else{
                    rs = connect2.s.executeQuery( query1 ) ;
                }

                table1.setModel( DbUtils.resultSetToTableModel(rs) ) ;

            }catch( Exception ae ){
                ae.printStackTrace() ;
            }

        }

    }/* ActionPerfomed Method End */

    public static void main(String[] args) {
        new SearchRoomClass() ;
    }
}/* SearchRoomClass End */
