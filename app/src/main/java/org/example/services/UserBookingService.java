package org.example.services;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.example.entities.Ticket;
import org.example.entities.Train;
import org.example.entities.User;
import org.example.utils.UserServiceUtil;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class UserBookingService {
    private User user;

    private static final String USERS_PATH = "app/src/main/java/org/example/localDb/users.json";

    private ObjectMapper objectMapper = new ObjectMapper();
    private List<User> userList;


    public UserBookingService(User user) throws  IOException{
        this.user = user;
        loadUsersFromFile();
        
    }

    public UserBookingService() throws IOException {
        loadUsersFromFile();;

    }

    private void loadUsersFromFile() throws IOException{
        File users = new File(USERS_PATH);
        
        userList = objectMapper.readValue(users, new TypeReference<List<User>>() {});
        //Type reference because the User should be derefernced first in runtime and 
        // then use it in List because List is expecting a generic 
    }

    public boolean loginUser(){
        Optional<User> foundUser = userList.stream().filter(user1 -> {
            return user1.getName().equals(user.getName()) && UserServiceUtil.checkPassword(user.getPassword() , user1.getHashPassword()) ; 
        }).findFirst();

        return foundUser.isPresent();
    }

        public Boolean signUp(User user1){
            try {
                userList.add(user1);
                saveUserListToFile();
                return Boolean.TRUE;
            } catch (Exception e) {
                return Boolean.FALSE;
            }

        }

    private void saveUserListToFile() throws IOException{
        File usersFile = new File(USERS_PATH);
        objectMapper.writeValue(usersFile, userList);
    }

    public void  fetchBooking(){
        user.printTickets();
    }

    public void setTickets(Ticket ticket) throws IOException{
        user.getTicketsBooked().add(ticket);
        saveUserListToFile();
    }

    public Boolean cancelBooking(String ticketId){


         boolean removed = user.getTicketsBooked().removeIf(ticket -> ticket.getTicketId().equals(ticketId));

        if (removed) {
            System.out.println("Ticket with ID " + ticketId + " has been canceled.");
            return Boolean.TRUE;
        } else {
            System.out.println("No ticket found with ID " + ticketId);
            return Boolean.FALSE;
        }

    }

    public List<Train> getTrains(String src, String dest){
        try {
            TrainService trainService = new TrainService();
            return trainService.searchTrains(src, dest);
        } catch (IOException e) {
            System.out.println("Error in getting trains.");
            return new ArrayList<>();
        }
    }

    public List<List<Integer>> fetchSeats(Train train){
        return train.getSeats();
    }

    public Boolean bookSeats(Train selectdTrain, int row, int col) throws IOException{
        try{
            TrainService trainService = new TrainService();

            List<List<Integer>> seats = selectdTrain.getSeats();

            if(row>=0 && row<seats.size()  &&  col>=0 && col<seats.get(row).size()){
                if(seats.get(row).get(col) == 0){
                    seats.get(row).add(col, 1);
                    selectdTrain.setSeats(seats);
                    trainService.addTrain(selectdTrain);
                    saveUserListToFile();
                    return true;
                }else{
                    System.out.println("Seat number is already booked...");
                    return false; //Seat is already booked
                }
            }else{
                System.out.println("Row number is out of bounds.");
                return false;
            }
        }catch (Exception e){
            System.out.println("Error in booking trains.");
            return Boolean.FALSE;
        }

    }
}
