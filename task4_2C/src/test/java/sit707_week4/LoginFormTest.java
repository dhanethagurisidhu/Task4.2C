package sit707_week4;

import org.junit.Assert;
import org.junit.Test;

/**
 * Tests functions in LoginForm.
 */
public class LoginFormTest {

    @Test
    public void testStudentIdentity() {
        String studentId = "225138489";
        Assert.assertNotNull("Student ID is null", studentId);
    }

    @Test
    public void testStudentName() {
        String studentName = "Gursharanpreet Singh Sidhu";
        Assert.assertNotNull("Student name is null", studentName);
    }

    @Test
    public void testFailEmptyUsernameAndEmptyPasswordAndDontCareValCode() {
        LoginStatus status = LoginForm.login(null, null);
        Assert.assertFalse(status.isLoginSuccess());
    }

    @Test
    public void testFailEmptyUsernameAndWrongPassword() {
        LoginStatus status = LoginForm.login(null, "wrong_pass");
        Assert.assertFalse(status.isLoginSuccess());
    }

    @Test
    public void testFailWrongUsernameAndWrongPassword() {
        LoginStatus status = LoginForm.login("wrong_user", "wrong_pass");
        Assert.assertFalse(status.isLoginSuccess());
    }

    @Test
    public void testFailCorrectUsernameAndEmptyPassword() {
        LoginStatus status = LoginForm.login("ahsan", null);
        Assert.assertFalse(status.isLoginSuccess());
    }

    @Test
    public void testFailCorrectUsernameAndWrongPassword() {
        LoginStatus status = LoginForm.login("ahsan", "wrong_pass");
        Assert.assertFalse(status.isLoginSuccess());
    }

    @Test
    public void testFailWrongUsernameAndCorrectPassword() {
        LoginStatus status = LoginForm.login("wrong_user", "ahsan_pass");
        Assert.assertFalse(status.isLoginSuccess());
    }

    @Test
    public void testSuccessCorrectUsernameAndCorrectPassword() {
        LoginStatus status = LoginForm.login("ahsan", "ahsan_pass");
        Assert.assertTrue(status.isLoginSuccess());
    }

    @Test
    public void testFailEmptyValidationCode() {
        Assert.assertFalse(LoginForm.validateCode(null));
    }

    @Test
    public void testFailWrongValidationCode() {
        Assert.assertFalse(LoginForm.validateCode("000000"));
    }

    @Test
    public void testSuccessCorrectValidationCode() {
        Assert.assertTrue(LoginForm.validateCode("123456"));
    }
}