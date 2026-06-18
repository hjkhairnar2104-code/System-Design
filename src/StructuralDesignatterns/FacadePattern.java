package StructuralDesignatterns;

class MovieServie{
    void selectMovie(String movie) {
        System.out.println("Movie is selected"+movie);
    }
}
class Paymentmovie{
    void selectpaymentmethod(String method){
        System.out.println("Payment method is"+method);
    }
}
class SeatService{
    void selectnoofseats(int seats){
        System.out.println("No of seats selected"+seats);
    }
}

class MovieBookingFacade{
    MovieServie movieServie=new MovieServie();
    Paymentmovie paymentmovie=new Paymentmovie();
    SeatService seatService=new SeatService();

    public void selectMovie(String moviename,String payemntgatway,int seats){
        movieServie.selectMovie(moviename);
        paymentmovie.selectpaymentmethod(payemntgatway);
        seatService.selectnoofseats(seats);
        System.out.println("Tickets booked successfully");
    }
}



public class FacadePattern {
    public static void main(String[] args){
        MovieBookingFacade movieBookingFacade=new MovieBookingFacade();
        movieBookingFacade.selectMovie("KGF","Razorpay",2);
    }
}
