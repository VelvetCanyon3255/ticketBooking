package org.example.entities;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

import java.util.List;

@JsonNaming (PropertyNamingStrategies.SnakeCaseStrategy.class)
@JsonIgnoreProperties(ignoreUnknown = true)
public class User {
    private String name;

    private String password;

    private String hashPassword;

    private List<Ticket> ticketsBooked;  

    private String userId;

    public User(){}

    public User(String name, String password, String hashPassword, List<Ticket>ticketsBooked,String userID){
        this. name = name;
        this. password = password;
        this. hashPassword =hashPassword;
        this. ticketsBooked = ticketsBooked;
        this. userId = userID;
    }

    public String getName(){
        return name;
    }

    public String getPassword(){
        return password;
    }

    public String getHashPassword(){
        return hashPassword;
    }
    public List<Ticket> getTicketsBooked(){
        return ticketsBooked;
    }

    public String getUserId(){
        return userId;
    }

    public void printTickets(){

        if(ticketsBooked.size()>0){
        for(int i = 0; i<ticketsBooked.size(); i++){
            System.out.println(ticketsBooked.get(i).getTicketInfo());
        }}
        else{
            System.out.println("No tickets booked");
        }
    }

    public void setName(String name){
       this.name = name;
    }

    public void setHashedPassword(String hp){
        this.hashPassword = hp;
    }

   
    public void setTicketsBooked(List<Ticket> tb){
        this.ticketsBooked = tb;
    }

    public void setUserId(String userId){
        this.userId= userId;
    }


}
