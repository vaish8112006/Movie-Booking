package MovieBooking;

public abstract class Screen {
    private int bookingId;
    private int ticketPrice;
    private int snackPrice;
    private int totalBill;
    private int convenienceFee;



    private Viewer viewer;




    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public int getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(int ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    public int getSnackPrice() {
        return snackPrice;
    }

    public void setSnackPrice(int snackPrice) {
        this.snackPrice = snackPrice;
    }

    public int getTotalBill() {
        return totalBill;
    }

    public void setTotalBill(int totalBill) {
        this.totalBill = totalBill;
    }


    public void calculateTicketPrice(){
        this.ticketPrice=this.viewer.getNumberOofSeats()*this.snackPrice;
        System.out.println("Ticket Price:"+ticketPrice);
    }
    public void calculateSnackPrice() {
        if (this.viewer.getWantsSnacks().equals("Yes")) {
            this.snackPrice = this.viewer.getSnackQuantity() * this.snackPrice;
        }
        if (this.viewer.getWantsSnacks().equals("No")) {
            this.snackPrice = viewer.getSnackQuantity() * this.snackPrice;
            System.out.println("Snacks Price:" + snackPrice);
        }
    }
    public void generalBill()  {
        this.totalBill=this.ticketPrice + this.snackPrice +this.convenienceFee;
        System.out.println("Total Bill: " + totalBill);
    }
    public void applyDiscount(){
        if(this.viewer.getNumberOofSeats()>=4) {
            int DiscountAmount = this.totalBill*10/100;
            this.totalBill = this.getTotalBill() - DiscountAmount;

            System.out.println("Discount Applied:" + DiscountAmount);
        }
    }


    public Viewer getViewer() {
        return viewer;
    }

    public void setViewer(Viewer viewer) {
        this.viewer = viewer;
    }
}



