package hospital;

/** Something that can receive charges and pay them off. */
public interface Billable {
    boolean addCharge(double amount);

    boolean payBill(double amount);
}
