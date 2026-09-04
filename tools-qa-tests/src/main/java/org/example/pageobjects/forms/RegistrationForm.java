package org.example.pageobjects.forms;

import org.example.data.schemas.RowTableTestSchema;
import org.example.elements.Input;
import org.example.elements.TextElement;
import org.example.forms.BaseForm;
import org.example.helpers.WaitHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;

public class RegistrationForm extends BaseForm {
    private static final String identityLocator = "//form[@id = 'userForm']";

    private final Input firstNameInput = new Input("//input[@id = 'firstName']", "First name input");
    private final Input lastNameInput = new Input("//input[@id = 'lastName']", "Last name input");
    private final Input userEmailInput = new Input("//input[@id = 'userEmail']", "User email input");
    private final Input ageInput = new Input("//input[@id = 'age']", "Age input");
    private final Input salaryInput = new Input("//input[@id = 'salary']", "Salary input");
    private final Input departmentInput = new Input("//input[@id = 'department']", "Department input");
    private final TextElement submitButton = new TextElement("//button[@id = 'submit']", "Submit button");

    public RegistrationForm() {
        super(identityLocator, "Registration form");
    }

    public void setUserData(RowTableTestSchema data) {
        firstNameInput.setValue(data.firstName());
        lastNameInput.setValue(data.lastName());
        userEmailInput.setValue(data.email());
        ageInput.setValue(String.valueOf(data.age()));
        salaryInput.setValue(String.valueOf(data.salary()));
        departmentInput.setValue(data.department());
    }

    public void clickSubmitButton() {
        submitButton.click();
    }

    public boolean isRegistrationFormClosed() {
        try {
            WaitHelper.waitForInvisibilityOfElement(By.xpath(identityLocator));
        } catch (TimeoutException e) {
            return false;
        }
        return true;
    }
}
