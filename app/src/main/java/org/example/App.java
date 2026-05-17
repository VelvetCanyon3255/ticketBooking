
package org.example;

import org.example.entities.Ticket;
import org.example.entities.Train;
import org.example.entities.User;
import org.example.services.TrainService;
import org.example.services.UserBookingService;
import org.example.utils.UserServiceUtil;

import java.io.IOException;
import java.util.*;

public class App {


    public static void main(String[] args) {

            System.out.println("Running Train Booking System");
            Scanner sc = new Scanner(System.in);
            int option = 0;

        UserBookingService userBookingService;
        User userToLogin = null;

        try{
            userBookingService = new UserBookingService();
        }catch (Exception e){
            System.out.println(e);
            return ;
        }

        Train trainSelectedForBooking = new Train();


        while(option!=7){
            System.out.println("Select an option");
            System.out.println("1. SignUp");
            System.out.println("2. Login");
            System.out.println("3. Fetch Booking Details");
            System.out.println("4. Search Trains");
            System.out.println("5. Book a seat");
            System.out.println("6. Cancel my booking");
            System.out.println("7. Exit");

            option = sc.nextInt();
            try{
            TrainService trainService = new TrainService();


            }catch (Exception e){
                System.out.println("Error in creating trainService");
            }

            switch (option){
                case 1: System.out.println("Enter name:");
                        String name = sc.next();
                        System.out.println("Enter password:");
                        String password = sc.next();

                        User userToSignUp = new User(name, password, UserServiceUtil.hashPassword(password), new ArrayList<>(),
                                UUID.randomUUID().toString());

                        userBookingService.signUp(userToSignUp);
                        break;
                case 2: System.out.println("Enter username:");
                        String username = sc.next();
                        System.out.println("Enter password:");
                        String password1 = sc.next();

                        userToLogin = new User(username, password1, UserServiceUtil.hashPassword(password1),
                                new ArrayList<>(), UUID.randomUUID().toString());

                        try{
                            userBookingService = new UserBookingService(userToLogin);
                            if(userBookingService.loginUser()){
                                System.out.println("Login successful");
                            }else{
                                System.out.println("Login unsuccessful");
                            }
                        }catch (Exception e){
                            System.out.println("Error in creating userBookingService while login");
                        }

                        break;
               case 3: System.out.println("Fetching Booking Details");
                    userBookingService.fetchBooking();
                    break;

                case 4: System.out.println("Enter source stataion: ");
                        String sourceStataion = sc.next();
                        System.out.println("Enter destination stataion: ");
                        String destinationStataion = sc.next();

                        List<Train> trains = userBookingService.getTrains(sourceStataion, destinationStataion);
                        try {
                            int index = 1;
                            for(Train train : trains){
                                System.out.println(index+ " " + train.getTrainId());
                                for(Map.Entry<String, String> e: train.getStationTimes().entrySet()){
                                    System.out.println("Station: " + e.getKey() + " Time: " + e.getValue());
                                }
                            }

                            System.out.println("Select a train by choosing 1,2,3..");
                            trainSelectedForBooking = trains.get(sc.nextInt());
                            Ticket ticket= new Ticket(UUID.randomUUID().toString(),userToLogin.getUserId(), sourceStataion, destinationStataion,"MM DD YYY", trainSelectedForBooking  );
                            userBookingService.setTickets(ticket);


                        }catch (Exception e){
                            System.out.println("Error in searching trains");
                        }
                        break;
                case 5: System.out.println("Select a seats out of this");
                        List<List<Integer>> seats = userBookingService.fetchSeats(trainSelectedForBooking);

                        for(List<Integer> seat : seats){
                            for(Integer i : seat){
                                System.out.print(i + " ");
                            }
                            System.out.println();
                        }

                        System.out.println("Select a seats out of this by typing the rows and columns");
                        System.out.println("Enter the row: ");
                        int row = sc.nextInt();
                        System.out.println("Enter the col: ");
                        int column = sc.nextInt();
                        System.out.println("Booking your seat");

                        try{
                            boolean booked = userBookingService.bookSeats(trainSelectedForBooking, row, column);
                            if(booked){
                            System.out.println("Seat booked successfully");
                            }else{
                                System.out.println("Seat unbooked successfully");
                            }
                            break;
                        }catch(IOException e){
                            System.out.println(e);
                        }
                case 6: System.out.println("Enter train ID you want to cancel: ");
                        userBookingService.cancelBooking(sc.next());
                        break;

                default: break;

            }

        }


    }
}
