package observer;

public class Admin implements Observer {

    private String name;

    public Admin(String name) {
        this.name = name;
    }

    @Override
    public void update(ParkingEvent event) {

        System.out.println(
                "[ADMIN : " + name + "] "
                + event.getMessage());

    }
}