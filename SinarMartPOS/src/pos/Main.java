package pos;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            FormPOS aplikasi = new FormPOS();
            aplikasi.setVisible(true);
        });

    }
}