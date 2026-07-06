package rentalkendaraan;

public class RentalKendaraan {
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> 
            new view.Dashboard().setVisible(true)
        );
    }
}