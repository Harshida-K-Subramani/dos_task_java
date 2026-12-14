class Mobile {
    private int battery;

    void setBattery(int battery) {
        if (battery >= 0 && battery <= 100) {
            this.battery = battery;
        } else {
            System.out.println("Invalid Battery Level");
        }
    }

    int getBattery() {
        return battery;
    }

    public static void main(String[] args) {
        Mobile m = new Mobile();

        m.setBattery(80);
        System.out.println("Battery: " + m.getBattery() + "%");

        m.setBattery(150);
    }
}