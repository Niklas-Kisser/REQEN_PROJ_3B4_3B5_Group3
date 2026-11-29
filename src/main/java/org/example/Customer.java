package org.example;

public class Customer {

    private final int customerID;
    private String name;
    private String email;
    private final CustomerAccount customerAccount;
    private final byte[] passwordSalt;
    private final byte[] passwordHash;

    public Customer(int customerID, String name, String email) {
        this(customerID, name, email, null);
    }

    public Customer(int customerID, String name, String email,
                    String password) {
        this.customerID = customerID;
        this.name = name;
        this.email = email;
        this.customerAccount = new CustomerAccount(customerID);

        this.passwordSalt = new byte[16];
        new java.security.SecureRandom().nextBytes(passwordSalt);

        this.passwordHash = password != null
                ? hashPassword(password)
                : null;
    }

    public int getCustomerID() {
        return customerID;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public CustomerAccount getCustomerAccount() {
        return customerAccount;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    private byte[] hashPassword(String password) {
        try {
            var specification = new javax.crypto.spec.PBEKeySpec(
                    password.toCharArray(), passwordSalt, 600000, 256);

            try {
                return javax.crypto.SecretKeyFactory
                        .getInstance("PBKDF2WithHmacSHA256")
                        .generateSecret(specification)
                        .getEncoded();
            } finally {
                specification.clearPassword();
            }
        } catch (java.security.GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }

    public boolean matchesPassword(String password) {
        return password != null
                && passwordHash != null
                && java.security.MessageDigest.isEqual(
                passwordHash, hashPassword(password));
    }
}