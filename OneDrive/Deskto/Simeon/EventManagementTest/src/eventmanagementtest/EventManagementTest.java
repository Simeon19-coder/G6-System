/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eventmanagementtest;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

/**
 *
 * @author ACER
 */
public class EventManagementTest extends JFrame implements ActionListener{
 /* private int eventId;
    private String name;
    private String date;
    //private LinkedList<Attendee> attendees;
    
     
    //Event constructor ☜(ﾟヮﾟ☜)
    public EventManagementTest(int eventId, String name, String date){
        this.eventId = eventId;
        this.name = name;
        this.date = date;
        //this.attendees = new LinkedList<>();
    }
    
    //Setters and getters ᕦ(ò_óˇ)ᕤ
    public int getEventId(){return eventId;}
    public String getName(){return name;}
    public String getDate(){return date;}
    //public LinkedList <Attendee> getAttendees() {return attendees;}

    public void setName(String name){this.name = name;}
    public void setDate(String date){this.date = date;} */
  
    
    //Components
    private JTabbedPane tabbedPane;
    
    EventManagementTest(){
        
        // 
        setTitle("Event Management System");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);    
        setLayout(null);
        
        
        // Tabs
        tabbedPane = new JTabbedPane();
        tabbedPane.setBounds(0,0,1000,30);
        tabbedPane.addTab("Events", new JPanel());
        tabbedPane.addTab("Attendees", new JPanel());
        tabbedPane.addTab("Reports", new JPanel());
        add(tabbedPane);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

 

    
}
