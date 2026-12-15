public class Race {
    String leader = "";
    int distance = 0;

    public void checkLeader(Car car) {
        int currentDistance = 24 * car.speed;
        if (currentDistance > distance) {
            distance = currentDistance;
            leader = car.name;
        }
    }
}
