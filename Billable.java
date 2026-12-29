/** Contract for anything that can be charged and can pay a bill. */
public interface Billable {
    boolean addCharge(double amount);

    boolean payBill(double amount);
}
