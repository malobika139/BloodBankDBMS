
package com.mycompany.bloodbankdbms;

import javax.swing.SwingUtilities;

public class BloodBankDBMS {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new LoginSelection();
            }
        });
    }
}
