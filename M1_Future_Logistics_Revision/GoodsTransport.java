package M1_Future_Logistics_Revision;

public abstract class GoodsTransport {
	// Protected variables so child classes can access
    protected String transportId;
    protected String transportDate;
    protected int transportRating;

    // 3-argument constructor
    public GoodsTransport(String transportId,
                          String transportDate,
                          int transportRating) {
        this.transportId = transportId;
        this.transportDate = transportDate;
        this.transportRating = transportRating;
    }

    // Getter methods
    public String getTransportId() {
        return transportId;
    }

    public String getTransportDate() {
        return transportDate;
    }

    public int getTransportRating() {
        return transportRating;
    }

    // Abstract methods
    public abstract String vehicleSelection();
    public abstract float calculateTotalCharge();


}
