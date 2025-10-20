public enum Prices {
    ECONOMY(3000),
    STANDARD(4500),
    LUX(9000),
    ULTRALUX(15000);
    private final int pricePerNight;

    Prices(int pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public int getPrice() {
        return pricePerNight;
    }
}
