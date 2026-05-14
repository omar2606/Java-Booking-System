
package com.mycompany.project_main;


public interface Payable {
    boolean paymentAccepted(double amount);

    boolean refund(double amount);
}
