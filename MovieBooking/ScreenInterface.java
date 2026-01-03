package MovieBooking;

public interface ScreenInterface {
        public String getBookingId();
        public void setBookingId(String bookingId);
        public int getTicketPrice();
        public void setTicketPrice(int ticketPrice);
        public int getSnackPrice();
        public void setSnackPrice(int snackPrice);
        public int getTotalBill();
        public void setTotalBill(int totalBill);
        public int getConvenienceFee();
        public void setConvenienceFee(int convenienceFee);
        public Viewer getViewer();
        public void setViewer(Viewer viewer);
        public void calculateTicketPrice();
        public void calculateSnackPrice();
        public void generateBill();
        public void applyDiscount();
    }

