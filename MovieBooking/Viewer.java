package MovieBooking;

public class Viewer {
    private int numberOofSeats;
    private String ScreenType;
    private String wantsSnacks;
    private int snackQuantity;
private int totalBill;


    private SilverScreen silverScreen;
    private GoldScreen goldScreen;

    public Viewer(){

    }


    public int getNumberOofSeats() {
        return numberOofSeats;
    }

    public void setNumberOofSeats(int numberOofSeats) {
        this.numberOofSeats = numberOofSeats;
    }

    public String getScreenType() {
        return ScreenType;
    }

    public void setScreenType(String screenType) {
        ScreenType = screenType;
    }

    public String getWantsSnacks() {
        return wantsSnacks;
    }

    public void setWantsSnacks(String wantsSnacks) {
        this.wantsSnacks = wantsSnacks;
    }

    public int getSnackQuantity() {
        return snackQuantity;
    }

    public void setSnackQuantity(int snackQuantity) {
        this.snackQuantity = snackQuantity;
    }



    public SilverScreen getSilverScreen() {
        return silverScreen;
    }

    public void setSilverScreen(SilverScreen silverScreen) {
        this.silverScreen = silverScreen;
    }

    public GoldScreen getGoldScreen() {
        return goldScreen;
    }

    public void setGoldScreen(GoldScreen goldScreen) {
        this.goldScreen = goldScreen;
    }

    public int getTotalBill() {
        return totalBill;
    }

    public void setTotalBill(int totalBill) {
        this.totalBill = totalBill;
    }
}
