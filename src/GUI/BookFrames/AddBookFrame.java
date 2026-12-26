package GUI.BookFrames;

import GUI.AdditionalClasses.*;
import Service.BooksService;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddBookFrame implements ActionListener {

    JFrame abFrame = new JFrame();
    CreateBackButton backButton = new CreateBackButton();
    CreateExitButton exitButton = new CreateExitButton();
    CreateSubmitButton submitButton = new CreateSubmitButton("Add Book");

    JTextField idTextField = new JTextField();
    JTextField titleTextField = new JTextField();
    JTextField authorTextField = new JTextField();
    JTextField quantityTextField = new JTextField();

    BooksService service = new BooksService();

    CreateLabel label1 = new CreateLabel("Add a Book");

    AddBookFrame(){
        submitButton.addActionListener(this);
        backButton.addActionListener(this);

        JScrollPane form = submitButton.form(abFrame,
                CreateSubmitButton.field("Book ID", idTextField),
                CreateSubmitButton.field("Book title", titleTextField),
                CreateSubmitButton.field("Author", authorTextField),
                CreateSubmitButton.field("Total copies", quantityTextField));
        label1.install(abFrame, form, backButton, exitButton);
        abFrame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if (e.getSource() == backButton){
            abFrame.dispose();
            new BooksHomeFrame();
            return;
        }
        if (e.getSource() == submitButton){
            try {
                int quantity = Integer.parseInt(quantityTextField.getText().trim());
                service.addBook(idTextField.getText(), titleTextField.getText(), authorTextField.getText(), quantity);
                new CreateDialogBox("Success", "Book added.");
                idTextField.setText("");
                titleTextField.setText("");
                authorTextField.setText("");
                quantityTextField.setText("");
            } catch (NumberFormatException ex){
                new CreateDialogBox("Error", "Enter a whole number for quantity.");
            } catch (IllegalArgumentException | IllegalStateException ex){
                new CreateDialogBox("Error", ex.getMessage());
            }
        }
    }
}
