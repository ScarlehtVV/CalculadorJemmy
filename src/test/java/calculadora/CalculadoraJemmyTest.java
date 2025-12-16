package calculadora;

import org.junit.jupiter.api.*;
import org.netbeans.jemmy.operators.*;

import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraJemmyTest {

    private JFrameOperator frame;
    private JTextFieldOperator display;

   
     
   @BeforeEach
    public void setUp() {
    new Thread(() -> CalculadoraUI.main(null)).start();
    frame = new JFrameOperator("Calculadora");
    display = new JTextFieldOperator(frame);

    // Reiniciar la calculadora
    new JButtonOperator(frame, "C").push();
}

    @Test
    public void testSuma() {
        new JButtonOperator(frame, "2").push();
        new JButtonOperator(frame, "+").push();
        new JButtonOperator(frame, "3").push();
        new JButtonOperator(frame, "=").push();

        assertEquals("5.0", display.getText(), "2 + 3 debe ser 5");
    }

    @Test
    public void testMultiplicacion() {
        new JButtonOperator(frame, "4").push();
        new JButtonOperator(frame, "*").push();
        new JButtonOperator(frame, "5").push();
        new JButtonOperator(frame, "=").push();

        assertEquals("20.0", display.getText());
    }

    @Test
    public void testDivision() {
        new JButtonOperator(frame, "8").push();
        new JButtonOperator(frame, "/").push();
        new JButtonOperator(frame, "2").push();
        new JButtonOperator(frame, "=").push();

        assertEquals("4.0", display.getText());
    }
}