public class Process {
    private String id;
    private int capacity;
    private boolean isLoad;

    public Process(String id, int capacity, boolean isLoad) {
        this.id = id;
        this.capacity = capacity;
        this.isLoad = isLoad;
    }

    public String getId() {
        return id;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isLoad() {
        return isLoad;
    }

    public void setLoad(boolean isLoad) {
        this.isLoad = isLoad;
    }

    @Override
    public String toString() {
        return "Process [id=" + id + ", capacity=" + capacity + ", isLoad=" + isLoad + "]";
    }
}
