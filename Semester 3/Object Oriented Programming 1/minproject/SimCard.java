public class SimCard {
    private String number;
    private boolean isActive;
    private double credit;

    public SimCard(String number) {
        this.number = number;
        this.isActive = false;
        this.credit = 20.0;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean isActive) {
        this.isActive = isActive;
    }

    public double getCredit() {
        return credit;
    }

    public void setCredit(double credit) {
        this.credit = credit;
    }

    public boolean sufficient(double amount) {
        return credit >= amount;
    }

    public void deduct(double amount) {
        if (sufficient(amount)) {
            credit -= amount;
        } else {
            System.out.println("Insufficient credit.");
        }
    }
}
