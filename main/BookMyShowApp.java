package main;

import java.util.List;
import java.util.Scanner;

import model.*;
import service.*;
import util.*;
import exception.*;

public class BookMyShowApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        UserService userService = new UserService();
        MovieService movieService = new MovieService();
        TheatreService theatreService = new TheatreService();
        BookingService bookingService = new BookingService();

        // Default Admin
        DataStore.users.add(new Admin(IdGenerator.generateUserId(), "admin", "Admin123"));

        boolean exit = false;

        while (!exit) {
            System.out.println("\n===== WELCOME TO BOOKMYSHOW =====");
            System.out.println("1. Admin Login");
            System.out.println("2. User Register");
            System.out.println("3. User Login");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            String mainChoice = scanner.nextLine().trim();

            switch (mainChoice) {

                // ================= ADMIN LOGIN =================
                case "1":
                    System.out.print("Admin Username: ");
                    String adminUsername = scanner.nextLine().trim();
                    System.out.print("Admin Password: ");
                    String adminPassword = scanner.nextLine().trim();

                    try {
                        Admin admin = (Admin) userService.loginUser(adminUsername, adminPassword);

                        boolean adminMenu = true;
                        while (adminMenu) {
                            System.out.println("\n--- ADMIN MENU ---");
                            System.out.println("1. Add Movie");
                            System.out.println("2. Add Theatre");
                            System.out.println("3. Create Show");
                            System.out.println("4. View Movies");
                            System.out.println("5. View Theatres");
                            System.out.println("6. Logout");
                            System.out.print("Choose an option: ");

                            String adminChoice = scanner.nextLine().trim();

                            switch (adminChoice) {
                         // Add Movie
                            case "1":
                                try {
                                    System.out.print("Movie Title: ");
                                    String title = scanner.nextLine().trim();
                                    System.out.print("Genre: ");
                                    String genre = scanner.nextLine().trim();
                                    System.out.print("Duration (minutes): ");
                                    int duration = Integer.parseInt(scanner.nextLine().trim());
                                    movieService.addMovie(title, genre, duration);
                                    System.out.println("Movie added successfully!");
                                } catch (Exception e) {
                                    System.out.println("Error: " + e.getMessage());
                                }
                                break;
                            case "2":
                                try {
                                    System.out.print("Theatre Name: ");
                                    String theatreName = scanner.nextLine().trim();
                                    System.out.print("Location: ");
                                    String location = scanner.nextLine().trim();

                                    theatreService.addTheatre(theatreName, location);
                                    System.out.println("Theatre added successfully!");
                                } catch (Exception e) {
                                    System.out.println("Error: " + e.getMessage());
                                }
                                break;

                            // Create Show
                            case "3":
                                try {
                                    if (DataStore.movies.isEmpty() || DataStore.theatres.isEmpty()) {
                                        System.out.println("Add movies and theatres first.");
                                        break;
                                    }

                                    System.out.println("\nAvailable Movies:");
                                    for (int i = 0; i < DataStore.movies.size(); i++) {
                                        System.out.println((i + 1) + ". " + DataStore.movies.get(i));
                                    }
                                    System.out.print("Select Movie (ID): ");
                                    String movieId = scanner.nextLine().trim();
                                    Movie selectedMovie = null;
                                    for (Movie m : DataStore.movies) {
                                        if (m.getMovieId().equalsIgnoreCase(movieId)) {
                                            selectedMovie = m;
                                            break;
                                        }
                                    }
                                    if (selectedMovie == null) {
                                        System.out.println("Invalid Movie ID selected.");
                                        break;
                                    }

                                    System.out.println("\nAvailable Theatres:");
                                    for (int i = 0; i < DataStore.theatres.size(); i++) {
                                        System.out.println((i + 1) + ". " + DataStore.theatres.get(i));
                                    }
                                    System.out.print("Select Theatre (ID): ");
                                    String theatreId = scanner.nextLine().trim();
                                    Theatre selectedTheatre = null;
                                    for (Theatre t : DataStore.theatres) {
                                        if (t.getTheatreId().equalsIgnoreCase(theatreId)) {
                                            selectedTheatre = t;
                                            break;
                                        }
                                    }
                                    if (selectedTheatre == null) {
                                        System.out.println("Invalid Theatre ID selected.");
                                        break;
                                    }


                                   

                                    System.out.print("Show Time (yyyy-MM-dd HH:mm): ");
                                    String showTime = scanner.nextLine().trim();
                                    System.out.print("Total Seats: ");
                                    int seats = Integer.parseInt(scanner.nextLine().trim());

                                    theatreService.createShow(selectedTheatre, selectedMovie, showTime, seats);
                                    System.out.println("Show created successfully!");
                                } catch (Exception e) {
                                    System.out.println("Error: " + e.getMessage());
                                }
                                break;


                                case "4":
                                    System.out.println("\n--- All Movies ---");
                                    for (Movie m : DataStore.movies) System.out.println(m);
                                    break;

                                case "5":
                                    System.out.println("\n--- All Theatres ---");
                                    for (Theatre t : DataStore.theatres) System.out.println(t);
                                    break;

                                case "6":
                                    adminMenu = false;
                                    break;

                                default:
                                    System.out.println("Invalid option. Please try again.");
                            }
                        }

                    } catch (InvalidLoginException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                // ================= USER REGISTER =================
                case "2":
                    System.out.print("Username: ");
                    String username = scanner.nextLine().trim();
                    System.out.print("Password: ");
                    String password = scanner.nextLine().trim();

                    try {
                        userService.registerUser(username, password);
                        System.out.println("User registered successfully!");
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                // ================= USER LOGIN =================
                case "3":
                    System.out.print("Username: ");
                    String userUsername = scanner.nextLine().trim();
                    System.out.print("Password: ");
                    String userPassword = scanner.nextLine().trim();

                    try {
                        Customer customer = (Customer) userService.loginUser(userUsername, userPassword);

                        boolean userMenu = true;
                        while (userMenu) {
                            System.out.println("\n--- USER MENU ---");
                            System.out.println("1. View Movies");
                            System.out.println("2. View Theatres");
                            System.out.println("3. View Shows");
                            System.out.println("4. Book Ticket");
                            System.out.println("5. Cancel Booking");
                            System.out.println("6. Logout");
                            System.out.print("Choose an option: ");

                            String userChoice = scanner.nextLine().trim();

                            switch (userChoice) {
                                case "1":
                                    System.out.println("\n--- Movies ---");
                                    for (Movie m : DataStore.movies) System.out.println(m);
                                    break;

                                case "2":
                                    System.out.println("\n--- Theatres ---");
                                    for (Theatre t : DataStore.theatres) System.out.println(t);
                                    break;

                                case "3":
                                    System.out.println("\n--- Shows ---");
                                    for (Theatre t : DataStore.theatres) {
                                        for (Show s : t.getShows()) System.out.println(s);
                                    }
                                    break;

                                case "4":
                                    if (DataStore.theatres.isEmpty()) {
                                        System.out.println("No theatres or shows available.");
                                        break;
                                    }

                                    System.out.println("\nSelect Theatre:");
                                    for (int i = 0; i < DataStore.theatres.size(); i++)
                                        System.out.println((i + 1) + ". " + DataStore.theatres.get(i));
                                    int selTheatreIndex = Integer.parseInt(scanner.nextLine().trim()) - 1;
                                    Theatre selTheatre = DataStore.theatres.get(selTheatreIndex);

                                    List<Show> shows = selTheatre.getShows();
                                    if (shows.isEmpty()) {
                                        System.out.println("No shows available in this theatre.");
                                        break;
                                    }
                                    System.out.println("\nSelect Show:");
                                    for (int i = 0; i < shows.size(); i++)
                                        System.out.println((i + 1) + ". " + shows.get(i));
                                    int selShowIndex = Integer.parseInt(scanner.nextLine().trim()) - 1;
                                    Show selShow = shows.get(selShowIndex);

                                    System.out.print("Seats Required: ");
                                    int reqSeats = Integer.parseInt(scanner.nextLine().trim());

                                    try {
                                        Booking booking = bookingService.bookTicket(customer, selShow, reqSeats);
                                        System.out.println("Booking Successful! Booking ID: " + booking.getBookingId());
                                    } catch (SeatNotAvailableException e) {
                                        System.out.println(e.getMessage());
                                    }
                                    break;

                                case "5":
                                    System.out.print("Enter Booking ID to Cancel: ");
                                    String bookingId = scanner.nextLine().trim();
                                    try {
                                        bookingService.cancelBooking(customer, bookingId);
                                        System.out.println("Booking Cancelled Successfully!");
                                    } catch (InvalidBookingException e) {
                                        System.out.println(e.getMessage());
                                    }
                                    break;

                                case "6":
                                    userMenu = false;
                                    break;

                                default:
                                    System.out.println("Invalid option. Please try again.");
                            }
                        }

                    } catch (InvalidLoginException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                // ================= EXIT =================
                case "4":
                    exit = true;
                    System.out.println("Thank you for using BookMyShow! Goodbye.");
                    break;

                default:
                    System.out.println("Invalid option. Choose between 1 and 4.");
            }
        }

        scanner.close();
    }
}
