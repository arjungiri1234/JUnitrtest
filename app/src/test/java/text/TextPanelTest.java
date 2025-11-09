package text;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for TextPanel class.
 * This  tests verify the correct initialization, layout, and text field management.
 */
class TextPanelTest {
    
    private TextPanel textPanel;
    
    /**
     * Set up test fixtures before each test.
     * Creates a fresh TextPanel instance with vertical axis (Y_AXIS).
     */
    @BeforeEach
    void setUp() {
        textPanel = new TextPanel(BoxLayout.Y_AXIS);
    }
    
    @Test
    @DisplayName("Test that TextPanel uses BoxLayout with correct axis")
    void testPanelLayout() {
        // Get the layout manager from the panel
        LayoutManager layout = textPanel.getLayout();
        
        // Verify it's a BoxLayout instance
        assertInstanceOf(BoxLayout.class, layout, 
            "TextPanel should use BoxLayout");
        
        // Create another panel with X_AXIS to verify axis parameter works
        TextPanel horizontalPanel = new TextPanel(BoxLayout.X_AXIS);
        LayoutManager horizontalLayout = horizontalPanel.getLayout();
        
        assertInstanceOf(BoxLayout.class, horizontalLayout, 
            "TextPanel with X_AXIS should also use BoxLayout");
    }
    
    @Test
    @DisplayName("Test that addTextFields creates correct number of text fields")
    void testAddTextFieldsCount() {
        // Add 5 text fields to the panel
        int expectedCount = 5;
        ArrayList<JTextField> textFields = textPanel.addTextFields(expectedCount);
        
        // Verify the returned ArrayList has correct size
        assertEquals(expectedCount, textFields.size(), 
            "ArrayList should contain 5 text fields");
        
        // Verify the panel has the same number of components
        assertEquals(expectedCount, textPanel.getComponentCount(), 
            "Panel should have 5 components added");
        
        // Verify all components are JTextFields
        for (Component comp : textPanel.getComponents()) {
            assertInstanceOf(JTextField.class, comp, 
                "All components should be JTextField instances");
        }
    }
    
    @Test
    @DisplayName("Test that text fields are properly added to both panel and ArrayList")
    void testTextFieldsAddedCorrectly() {
        // Add 3 text fields
        ArrayList<JTextField> textFields = textPanel.addTextFields(3);
        
        // Get components from the panel
        Component[] components = textPanel.getComponents();
        
        // Verify each text field in ArrayList is also in the panel
        for (int i = 0; i < textFields.size(); i++) {
            JTextField textFieldFromList = textFields.get(i);
            Component componentFromPanel = components[i];
            
            // Verify they are the same object reference
            assertSame(textFieldFromList, componentFromPanel, 
                "Text field at index " + i + " should be the same object in both ArrayList and panel");
            
            // Verify it's not null
            assertNotNull(textFieldFromList, 
                "Text field at index " + i + " should not be null");
        }
    }
    
    @Test
    @DisplayName("Test edge case: adding zero text fields")
    void testAddZeroTextFields() {
        // Add 0 text fields
        ArrayList<JTextField> textFields = textPanel.addTextFields(0);
        
        // Verify empty ArrayList is returned
        assertEquals(0, textFields.size(), 
            "ArrayList should be empty when adding 0 fields");
        
        // Verify no components added to panel
        assertEquals(0, textPanel.getComponentCount(), 
            "Panel should have no components when adding 0 fields");
    }
}