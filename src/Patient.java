package hospital;

import java.util.Locale;

public class Patient extends Person implements Billable {
    private String diagnosis = "Not assigned";
    private double outstandingBalance = 0;

    public Patient() {
        super();
    }

    public Patient(String name, int age, String diagnosis, double outstandingBalance) {
        super(name, age);
        setDiagnosisIfValid(diagnosis);
        if (Double.isFinite(outstandingBalance) && outstandingBalance >= 0) {
            this.outstandingBalance = outstandingBalance;
        }
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public boolean setDiagnosis(String diagnosis) {
        return setDiagnosisIfValid(diagnosis);
    }

    /** Read-only from outside: only addCharge and payBill change the balance. */
    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    @Override
    public boolean addCharge(double amount) {
        if (!isAmountValid(amount) || !Double.isFinite(outstandingBalance + amount)) {
            return false;
        }
        outstandingBalance += amount;
        return true;
    }

    @Override
    public boolean payBill(double amount) {
        if (!isAmountValid(amount) || amount > outstandingBalance) {
            return false;
        }
        outstandingBalance -= amount;
        return true;
    }

    /** Medical card number, built from the protected id of Person. */
    public String getCardNumber() {
        return String.format("CARD-%03d", id);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.printf(Locale.US, "    patient, %s, diagnosis: %s, to pay: %.2f KZT%n",
                getCardNumber(), diagnosis, outstandingBalance);
    }

    @Override
    public String toString() {
        return "Patient " + super.toString() + ", diagnosis: " + diagnosis
                + ", balance: " + outstandingBalance;
    }

    private boolean setDiagnosisIfValid(String value) {
        if (value == null || value.isBlank()) {
            return false;
        }
        diagnosis = value;
        return true;
    }

    private boolean isAmountValid(double amount) {
        return Double.isFinite(amount) && amount > 0;
    }
}
