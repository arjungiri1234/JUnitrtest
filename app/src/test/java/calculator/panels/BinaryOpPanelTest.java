package calculator.panels;

import calculator.utilities.CustomButton;
import calculator.utilities.OperatorHandler;
import calculator.utilities.UIColors;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for BinaryOpPanel class.
 * Tests verify the correct initialization and structure of binary operator buttons.
 */
class BinaryOpPanelTest {
    
    private BinaryOpPanel binaryOpPanel;
    private JPanel subRegion;
    private TestOperatorHandler operatorHandler;
    
    /**
     * Set up test fixtures before each test.
     * Creates a fresh instance of BinaryOpPanel with mock dependencies.
     */
    @BeforeEach
    void setUp() {
        subRegion = new JPanel(new BorderLayout());
        operatorHandler = new TestOperatorHandler();
        binaryOpPanel = new BinaryOpPanel(subRegion, operatorHandler);
    }
    
    /**
     * Test stub for OperatorHandler.
     * Extends OperatorHandler with no-op implementation for testing purposes.
     */
    private static class TestOperatorHandler extends OperatorHandler {
        public TestOperatorHandler() {
            super(null); // Pass null since we're not testing OperatorHandler behavior
        }
        
        @Override
        public void actionPerformed(ActionEvent e) {
            // Empty implementation - we only need a valid OperatorHandler instance
        }
    }
    
    @Test
    @DisplayName("Test that BinaryOpPanel uses GridLayout with correct configuration")
    void testPanelLayout() {
        // Get the layout manager from the panel
        LayoutManager layout = binaryOpPanel.getLayout();
        
        // Verify it's a GridLayout instance
        assertInstanceOf(GridLayout.class, layout, 
            "BinaryOpPanel should use GridLayout");
        
        // Cast to GridLayout to access specific properties
        GridLayout gridLayout = (GridLayout) layout;
        
        // Verify layout configuration matches BinaryOpPanel specification
        assertEquals(5, gridLayout.getRows(), 
            "GridLayout should have 5 rows");
        assertEquals(1, gridLayout.getColumns(), 
            "GridLayout should have 1 column");
        assertEquals(10, gridLayout.getHgap(), 
            "GridLayout should have horizontal gap of 10");
        assertEquals(10, gridLayout.getVgap(), 
            "GridLayout should have vertical gap of 10");
    }
    
    @Test
    @DisplayName("Test that correct number of buttons are added to BinaryOpPanel")
    void testButtonCount() {
        // Count only the buttons in the BinaryOpPanel
        // Note: The = button is added to subRegion, not to the panel itself
        int buttonCount = 0;
        for (Component comp : binaryOpPanel.getComponents()) {
            if (comp instanceof CustomButton) {
                buttonCount++;
            }
        }
        
        // Should have exactly 4 buttons: /, x, +, -
        assertEquals(4, buttonCount, 
            "BinaryOpPanel should contain 4 buttons (/, x, +, -)");
    }
    
    @Test
    @DisplayName("Test that equals button is added to subRegion with correct properties")
    void testEqualsButtonInSubRegion() {
        // Search for the equals button in the subRegion (not in the main panel)
        CustomButton equalsButton = null;
        for (Component comp : subRegion.getComponents()) {
            if (comp instanceof CustomButton) {
                CustomButton btn = (CustomButton) comp;
                if ("=".equals(btn.getActionCommand())) {
                    equalsButton = btn;
                    break;
                }
            }
        }
        
        // Verify equals button exists in subRegion
        assertNotNull(equalsButton, 
            "Equals button should be added to subRegion");
        
        // Verify button text
        assertEquals("=", equalsButton.getText(), 
            "Equals button should have text '='");
        
        // Verify equals button has special color (different from other binary operators)
        assertEquals(UIColors.equalColor, equalsButton.getBackground(), 
            "Equals button should have equalColor background");
        
        // Verify equals button is positioned correctly in BorderLayout
        BorderLayout layout = (BorderLayout) subRegion.getLayout();
        Component southComponent = layout.getLayoutComponent(BorderLayout.SOUTH);
        assertEquals(equalsButton, southComponent, 
            "Equals button should be in SOUTH position of subRegion");
    }
    
    @Test
    @DisplayName("Test that all operator buttons have correct action listeners and properties")
    void testOperatorButtonsProperties() {
        // Define expected operators in order (/, x, +, -)
        String[] expectedOps = {"/", "x", "+", "-"};
        
        // Get all components from the BinaryOpPanel
        Component[] components = binaryOpPanel.getComponents();
        
        // Verify each button has correct properties
        for (int i = 0; i < expectedOps.length; i++) {
            // Verify component is a CustomButton
            assertInstanceOf(CustomButton.class, components[i], 
                "Component should be a CustomButton");
            
            CustomButton button = (CustomButton) components[i];
            String expectedOp = expectedOps[i];
            
            // Verify button displays correct operator text
            assertEquals(expectedOp, button.getText(), 
                "Button text should match operator: " + expectedOp);
            
            // Verify action command matches operator (used when button is clicked)
            assertEquals(expectedOp, button.getActionCommand(), 
                "Button action command should match operator: " + expectedOp);
            
            // Verify button has correct background color
            assertEquals(UIColors.binaryOpColor, button.getBackground(), 
                "Button should have binaryOpColor background");
            
            // Verify action listener is attached (operatorHandler should be listening)
            assertTrue(button.getActionListeners().length > 0, 
                "Button should have at least one action listener");
        }
    }
}