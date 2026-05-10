import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegistrationForm extends JFrame {
    private JTextField nameField, birthDateField, registrationNumberField, phoneField, addressField, emailField;
    private JButton submitButton;

    public RegistrationForm() {
        setTitle("Form Pendaftaran Mahasiswa Baru");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(8, 2, 10, 10));

        // Nama Lengkap
        JLabel nameLabel = new JLabel("Nama Lengkap:");
        nameLabel.setFont(new Font("Arial", Font.BOLD, 12));
        add(nameLabel);
        nameField = new JTextField();
        add(nameField);

        // Tanggal Lahir
        JLabel birthLabel = new JLabel("Tanggal Lahir (DD/MM/YYYY):");
        birthLabel.setFont(new Font("Arial", Font.BOLD, 12));
        add(birthLabel);
        birthDateField = new JTextField();
        add(birthDateField);

        // Nomor Pendaftaran
        JLabel regLabel = new JLabel("Nomor Pendaftaran:");
        regLabel.setFont(new Font("Arial", Font.BOLD, 12));
        add(regLabel);
        registrationNumberField = new JTextField();
        add(registrationNumberField);

        // No. Telp
        JLabel phoneLabel = new JLabel("No. Telp:");
        phoneLabel.setFont(new Font("Arial", Font.BOLD, 12));
        add(phoneLabel);
        phoneField = new JTextField();
        add(phoneField);

        // Alamat
        JLabel addressLabel = new JLabel("Alamat:");
        addressLabel.setFont(new Font("Arial", Font.BOLD, 12));
        add(addressLabel);
        addressField = new JTextField();
        add(addressField);

        // E-mail
        JLabel emailLabel = new JLabel("E-mail:");
        emailLabel.setFont(new Font("Arial", Font.BOLD, 12));
        add(emailLabel);
        emailField = new JTextField();
        add(emailField);

        // Tombol Submit
        add(new JLabel(""));
        submitButton = new JButton("Submit");
        submitButton.setBackground(Color.GREEN);
        submitButton.setForeground(Color.WHITE);
        add(submitButton);

        // Action Listener
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (validateFields()) {
                    int result = JOptionPane.showConfirmDialog(RegistrationForm.this,
                            "Apakah anda yakin data yang Anda isi sudah benar?",
                            "Konfirmasi", JOptionPane.YES_NO_OPTION);
                    if (result == JOptionPane.YES_OPTION) {
                        showDataWindow();
                    }
                }
            }
        });
    }

    private boolean validateFields() {
        if (nameField.getText().trim().isEmpty() ||
                birthDateField.getText().trim().isEmpty() ||
                registrationNumberField.getText().trim().isEmpty() ||
                phoneField.getText().trim().isEmpty() ||
                addressField.getText().trim().isEmpty() ||
                emailField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua kolom harus diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    private void showDataWindow() {
        JFrame dataFrame = new JFrame("Data Pendaftaran");
        dataFrame.setSize(300, 250);
        dataFrame.setLayout(new GridLayout(7, 1));

        dataFrame.add(new JLabel("Nama Lengkap: " + nameField.getText()));
        dataFrame.add(new JLabel("Tanggal Lahir: " + birthDateField.getText()));
        dataFrame.add(new JLabel("Nomor Pendaftaran: " + registrationNumberField.getText()));
        dataFrame.add(new JLabel("No. Telp: " + phoneField.getText()));
        dataFrame.add(new JLabel("Alamat: " + addressField.getText()));
        dataFrame.add(new JLabel("E-mail: " + emailField.getText()));

        JButton closeButton = new JButton("Tutup");
        closeButton.addActionListener(e -> dataFrame.dispose());
        dataFrame.add(closeButton);

        dataFrame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RegistrationForm().setVisible(true));
    }
}