package MovieBooking;

public class GoldScreen extends Screen{


    public GoldScreen(int bookingId, int ticketPrice, int snackPrice, int totalBill, Viewer Viewer) {
        this.setBookingId(bookingId);
        this.setSnackPrice (snackPrice);
        this.setTicketPrice(ticketPrice);
        this.setTotalBill(totalBill);
        this.setViewer (Viewer);
    }
}





