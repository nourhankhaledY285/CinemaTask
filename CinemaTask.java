import java.util.Scanner;

public class Main {
       public static void DisplaySeats(char[][] seats) {
        System.out.println("\nSeats:");
        for (int i = 0; i < seats.length; i++) {
             for (int j = 0; j < seats[i].length; j++) {
            System.out.print(seats[i][j]+" ");
        }
             System.out.println();
        }
    }
      public static void BookSeat(char [][] seats) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of cinema seat: ");
        int seatNumber = input.nextInt();
          
         int row= seatNumber/10;
         int seatNum= seatNumber%10;
          if(row>0&&row<=seats.length){
              if(seatNum>0&&seatNum<=seats[0].length){
                  if(seats[row-1][seatNum-1]=='O'){
                  seats[row-1][seatNum-1]='X';
                  System.out.println("seat is booked now");
                  return;
                  }
                  else{
                        System.out.println("Seat is already booked");
                  return;
                  }
              }
          }
               System.out.println("invalid seat number");
        }
    

   public static void CancelBook(char [][] seats) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of cinema seat: ");
        int seatNumber = input.nextInt();
          
         int row= seatNumber/10;
         int seatNum= seatNumber%10;
          if(row>0&&row<=seats.length){
              if(seatNum>0&&seatNum<=seats[0].length){
                  if(seats[row-1][seatNum-1]=='X'){
                  seats[row-1][seatNum-1]='O';
                 System.out.println("booking is canceled now");
                  return;
                  }
                  else{
                        System.out.println("Seat is not booked");
                  return;
                  }
              }
          }
               System.out.println("invalid seat number");
        }
    
   public static void ShowAllMovies(String [] movies) {
        System.out.println("\nMovies:");
        for (int i = 0; i < movies.length; i++) {
            System.out.println(movies[i]);
        }
    }
   public static void ShowNumberOfAvailableAndBookedSeats(char [][]seats){
       int availableSeats=0;
       int bookedSeats=0;
          for (int i = 0; i < seats.length; i++) {
             for (int j = 0; j < seats[i].length; j++) {
            if(seats[i][j]=='O'){
                availableSeats++;
            }
           else if(seats[i][j]=='X'){
                bookedSeats++;
            }
        }
    }
        System.out.println("Available seats numbers are: "+ availableSeats);
        System.out.println("Booked seats numbers are: "+ bookedSeats);
   }
    public static boolean IsOccupancyExceeds (char [][] seats){
      int bookedSeats=0;
          for (int i = 0; i < seats.length; i++) {
             for (int j = 0; j < seats[i].length; j++) {
                 if(seats[i][j]=='X'){
                bookedSeats++;
            }
        }
    }
        double range= (seats.length+seats[0].length)*80/100;
               if(bookedSeats > range ){
             return true;
             }
                return false;
}
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of cinema rows: ");
        int size = input.nextInt();
    System.out.print("Enter the number of seats: ");
                int seatsNumbers = input.nextInt();
        char[][] seats = new char[size][seatsNumbers];

        for (int i = 0; i < size; i++) {

                for (int j = 0; j < seatsNumbers; j++) {
                 seats[i][j] = 'O';
                    }  
        }

        System.out.print("Enter the number of movies: ");
        int moviesSize = input.nextInt();

        String[] movieNames = new String[moviesSize];
        System.out.println("Enter the Movies Names: ");
        for (int i = 0; i < moviesSize; i++) {
                 movieNames[i] = input.next();
        }
        loob: while(true){
            if(IsOccupancyExceeds(seats)){

                    System.out.println("Almost Full");
            }
    System.out.println("plese select option number: ");
 System.out.print("1. Display Seats\n 2. Book Seat\n 3. Cancel Booking\n 4. Show all movies.\n 5. Show number of available and booked seats\n 0. Exit\n");
        int option = input.nextInt();
        switch(option){
            case 1-> DisplaySeats(seats);
            case 2-> BookSeat(seats);
            case 3-> CancelBook(seats);
            case 4-> ShowAllMovies(movieNames);
            case 5-> ShowNumberOfAvailableAndBookedSeats(seats);
            case 0-> {break loob;}
        }
        }
        input.close();
    }
}
