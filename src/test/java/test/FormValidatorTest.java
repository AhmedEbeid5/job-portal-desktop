package test;

import com.jobportal.desktop.common.validation.FormValidator;
import org.junit.jupiter.api.Test;

import java.time.Year;

import static org.junit.jupiter.api.Assertions.*;

class FormValidatorTest {

    private static final String VALID_PHONE = "01012345678";
    private static final String VALID_PASSWORD = "secret123";
    private static final String VALID_WEBSITE = "https://example.com";
    private static final String VALID_LOGO = "https://example.com/logo.png";

    @Test
    void validateLogin_checksAllBranchesAndPrecedence() {
        assertAll(
                () -> assertEquals("Email is required.", FormValidator.validateLogin("   ", VALID_PASSWORD)),
                () -> assertEquals("Enter a valid email address.", FormValidator.validateLogin("not-an-email", VALID_PASSWORD)),
                () -> assertEquals("Password is required.", FormValidator.validateLogin("user@example.com", "")),
                () -> assertNull(FormValidator.validateLogin("user@example.com", VALID_PASSWORD)),
                () -> assertNull(FormValidator.validateLogin("  user@example.com  ", VALID_PASSWORD))
        );
    }

    @Test
    void validateSignUp_checksAllRulesAndPrecedence() {
        assertAll(
                () -> assertEquals("Name is required.", FormValidator.validateSignUp("   ", "a@b.com", VALID_PHONE, VALID_PASSWORD)),
                () -> assertEquals("Email is required.", FormValidator.validateSignUp("Ali", "  ", VALID_PHONE, VALID_PASSWORD)),
                () -> assertEquals("Enter a valid email address.", FormValidator.validateSignUp("Ali", "bad-email", VALID_PHONE, VALID_PASSWORD)),
                () -> assertEquals("Mobile number is required.", FormValidator.validateSignUp("Ali", "a@b.com", null, VALID_PASSWORD)),
                () -> assertEquals("Mobile number must be 11 digits.", FormValidator.validateSignUp("Ali", "a@b.com", "010123", VALID_PASSWORD)),
                () -> assertEquals("Mobile number must contain digits only.", FormValidator.validateSignUp("Ali", "a@b.com", "0101234567a", VALID_PASSWORD)),
                () -> assertEquals("Password is required.", FormValidator.validateSignUp("Ali", "a@b.com", VALID_PHONE, "   ")),
                () -> assertEquals("Password must be at least 8 characters.", FormValidator.validateSignUp("Ali", "a@b.com", VALID_PHONE, "1234567")),
                () -> assertNull(FormValidator.validateSignUp("  Ali  ", "  a@b.com  ", VALID_PHONE, "veryLongPassword123"))
        );
    }

    @Test
    void validateProfile_checksOptionalFieldsAndBoundaries() {
        assertAll(
                () -> assertNull(FormValidator.validateProfile("  ", "a".repeat(80), "c".repeat(500))),
                () -> assertEquals("Job title is too long.", FormValidator.validateProfile("a".repeat(81), "Cairo", "Bio")),
                () -> assertEquals("Location is too long.", FormValidator.validateProfile("Dev", "b".repeat(81), "Bio")),
                () -> assertEquals("Bio must be 500 characters or less.", FormValidator.validateProfile("Dev", "Cairo", "c".repeat(501)))
        );
    }

    @Test
    void validateCompany_checksRequiredFieldsBoundsAndUrls() {
        String currentYear = String.valueOf(Year.now().getValue());

        assertAll(
                () -> assertNull(FormValidator.validateCompany(
                        "Acme", "Software", "50-200", "Cairo", currentYear, "120",
                        "  " + VALID_WEBSITE + "  ", "  " + VALID_LOGO + "  ", "Builds apps"
                )),
                () -> assertEquals("Company name is required.", FormValidator.validateCompany(
                        " ", "Software", "50-200", "Cairo", "2010", "120", VALID_WEBSITE, null, "Desc"
                )),
                () -> assertEquals("Industry is required.", FormValidator.validateCompany(
                        "Acme", "", "50-200", "Cairo", "2010", "120", VALID_WEBSITE, null, "Desc"
                )),
                () -> assertEquals("Company size is required.", FormValidator.validateCompany(
                        "Acme", "Software", "  ", "Cairo", "2010", "120", VALID_WEBSITE, null, "Desc"
                )),
                () -> assertEquals("Locations is required.", FormValidator.validateCompany(
                        "Acme", "Software", "50-200", null, "2010", "120", VALID_WEBSITE, null, "Desc"
                )),
                () -> assertEquals("Founding year is required.", FormValidator.validateCompany(
                        "Acme", "Software", "50-200", "Cairo", "  ", "120", VALID_WEBSITE, null, "Desc"
                )),
                () -> assertEquals("Enter a valid founding year.", FormValidator.validateCompany(
                        "Acme", "Software", "50-200", "Cairo", "1800", "120", VALID_WEBSITE, null, "Desc"
                )),
                () -> assertEquals("Employee count is required.", FormValidator.validateCompany(
                        "Acme", "Software", "50-200", "Cairo", "2010", "", VALID_WEBSITE, null, "Desc"
                )),
                () -> assertEquals("Enter a valid employee count.", FormValidator.validateCompany(
                        "Acme", "Software", "50-200", "Cairo", "2010", "0", VALID_WEBSITE, null, "Desc"
                )),
                () -> assertEquals("Website is required.", FormValidator.validateCompany(
                        "Acme", "Software", "50-200", "Cairo", "2010", "120", " ", null, "Desc"
                )),
                () -> assertEquals("Enter a valid website URL.", FormValidator.validateCompany(
                        "Acme", "Software", "50-200", "Cairo", "2010", "120", "ftp://example.com", null, "Desc"
                )),
                () -> assertEquals("Enter a valid logo URL.", FormValidator.validateCompany(
                        "Acme", "Software", "50-200", "Cairo", "2010", "120", VALID_WEBSITE, "bad-logo", "Desc"
                )),
                () -> assertEquals("Description is required.", FormValidator.validateCompany(
                        "Acme", "Software", "50-200", "Cairo", "2010", "120", VALID_WEBSITE, null, "  "
                ))
        );
    }

    @Test
    void validateJob_checksFieldsSalariesBoundsAndRange() {
        assertAll(
                () -> assertNull(FormValidator.validateJob(
                        "Dev", "Cairo", "Hybrid", "Contract", "Engineering", "Senior",
                        "  1000.50  ", "  2000.00  ", "USD", "Monthly", "Desc", "Req"
                )),
                () -> assertEquals("Job title is required.", FormValidator.validateJob(
                        "", "Cairo", "Remote", "Full-time", "Engineering", "Mid",
                        "15000", "25000", "EGP", "Monthly", "Desc", "Req"
                )),
                () -> assertEquals("Location is required.", FormValidator.validateJob(
                        "Dev", " ", "Remote", "Full-time", "Engineering", "Mid",
                        "15000", "25000", "EGP", "Monthly", "Desc", "Req"
                )),
                () -> assertEquals("Work type is required.", FormValidator.validateJob(
                        "Dev", "Cairo", null, "Full-time", "Engineering", "Mid",
                        "15000", "25000", "EGP", "Monthly", "Desc", "Req"
                )),
                () -> assertEquals("Job type is required.", FormValidator.validateJob(
                        "Dev", "Cairo", "Remote", "", "Engineering", "Mid",
                        "15000", "25000", "EGP", "Monthly", "Desc", "Req"
                )),
                () -> assertEquals("Category is required.", FormValidator.validateJob(
                        "Dev", "Cairo", "Remote", "Full-time", " ", "Mid",
                        "15000", "25000", "EGP", "Monthly", "Desc", "Req"
                )),
                () -> assertEquals("Experience is required.", FormValidator.validateJob(
                        "Dev", "Cairo", "Remote", "Full-time", "Engineering", "",
                        "15000", "25000", "EGP", "Monthly", "Desc", "Req"
                )),
                () -> assertEquals("Minimum salary is required.", FormValidator.validateJob(
                        "Dev", "Cairo", "Remote", "Full-time", "Engineering", "Mid",
                        "", "25000", "EGP", "Monthly", "Desc", "Req"
                )),
                () -> assertEquals("Enter a valid minimum salary.", FormValidator.validateJob(
                        "Dev", "Cairo", "Remote", "Full-time", "Engineering", "Mid",
                        "-1", "25000", "EGP", "Monthly", "Desc", "Req"
                )),
                () -> assertEquals("Maximum salary is required.", FormValidator.validateJob(
                        "Dev", "Cairo", "Remote", "Full-time", "Engineering", "Mid",
                        "15000", "  ", "EGP", "Monthly", "Desc", "Req"
                )),
                () -> assertEquals("Enter a valid maximum salary.", FormValidator.validateJob(
                        "Dev", "Cairo", "Remote", "Full-time", "Engineering", "Mid",
                        "15000", "-5", "EGP", "Monthly", "Desc", "Req"
                )),
                () -> assertEquals("Maximum salary must be greater than minimum salary.", FormValidator.validateJob(
                        "Dev", "Cairo", "Remote", "Full-time", "Engineering", "Mid",
                        "30000", "25000", "EGP", "Monthly", "Desc", "Req"
                )),
                () -> assertEquals("Currency is required.", FormValidator.validateJob(
                        "Dev", "Cairo", "Remote", "Full-time", "Engineering", "Mid",
                        "15000", "25000", "", "Monthly", "Desc", "Req"
                )),
                () -> assertEquals("Salary period is required.", FormValidator.validateJob(
                        "Dev", "Cairo", "Remote", "Full-time", "Engineering", "Mid",
                        "15000", "25000", "EGP", " ", "Desc", "Req"
                )),
                () -> assertEquals("Description is required.", FormValidator.validateJob(
                        "Dev", "Cairo", "Remote", "Full-time", "Engineering", "Mid",
                        "15000", "25000", "EGP", "Monthly", "", "Req"
                )),
                () -> assertEquals("Requirements is required.", FormValidator.validateJob(
                        "Dev", "Cairo", "Remote", "Full-time", "Engineering", "Mid",
                        "15000", "25000", "EGP", "Monthly", "Desc", "   "
                ))
        );
    }

    @Test
    void parseInt_handlesValidBoundsAndInvalidInputs() {
        assertAll(
                () -> assertEquals(42, FormValidator.parseInt("  42  ")),
                () -> assertEquals(Integer.MAX_VALUE, FormValidator.parseInt(String.valueOf(Integer.MAX_VALUE))),
                () -> assertNull(FormValidator.parseInt(null)),
                () -> assertNull(FormValidator.parseInt("abc")),
                () -> assertNull(FormValidator.parseInt("99999999999999999999"))
        );
    }
}