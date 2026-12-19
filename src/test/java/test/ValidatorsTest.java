package test;

import com.jobportal.desktop.util.Validators;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import java.math.BigDecimal;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import static org.junit.jupiter.api.Assertions.*;

class ValidatorsTest {

    private static void assertAllTrue(String[] inputs, Predicate<String> predicate) {
        List<Executable> checks = new ArrayList<>();
        for (String input : inputs) {
            checks.add(() -> assertTrue(predicate.test(input), "Expected true for: " + input));
        }
        assertAll(checks);
    }

    private static void assertAllFalse(String[] inputs, java.util.function.Predicate<String> predicate) {
        List<Executable> checks = new ArrayList<>();
        for (String input : inputs) {
            checks.add(() -> assertFalse(predicate.test(input), "Expected false for: " + input));
        }
        assertAll(checks);
    }

    @Test
    void isBlank_handlesBlankAndNonBlankStrings() {
        String[] blanks = {null, "", " ", "\t", "\n", "   \t  "};
        String[] nonBlanks = {"a", "user@example.com", "  text  "};

        assertAllTrue(blanks, Validators::isBlank);
        assertAllFalse(nonBlanks, Validators::isBlank);
    }

    @Test
    void isEmail_acceptsValidAndRejectsInvalidOrUnTrimmed() {
        String[] valid = {
                "user@example.com",
                "first.last+tag@sub.domain.org",
                "a@b.co",
                "user_name%1-2@example.io"
        };
        String[] invalid = {
                null,
                "",
                "   ",
                "     user@example.com",
                "  user@example.com  ",
                "user@example.com   ",
                "no-at-symbol",
                "user@",
                "@example.com",
                "user@.com",
                "user@domain.",
                "user@domain",
                "user..name@example.com",
                ".user@example.com",
                "user.@example.com",
                "user name@example.com",
                "user@@example.com",
                "\"user\"@example.com",
                "user@[127.0.0.1]"
        };

        assertAllTrue(valid, Validators::isEmail);
        assertAllFalse(invalid, Validators::isEmail);
    }

    @Test
    void isEmail_enforcesMaxTotalAndLocalPartLengths() {
        String maxLocal = "a".repeat(64);
        String overLocal = "a".repeat(65);
        assertAll(
                () -> assertTrue(Validators.isEmail(maxLocal + "@example.com")),
                () -> assertFalse(Validators.isEmail(overLocal + "@example.com")),
                () -> assertFalse(Validators.isEmail("a".repeat(250) + "@b.co"))
        );
    }

    @Test
    void isUrl_acceptsHttpHttpsAndRejectsInvalid() {
        String[] valid = {
                "http://example.com",
                "https://example.com/jobs",
                "  HTTP://example.com:8080  ",
                "HTTPS://example.com",
                "https://sub.domain.example.com/path?q=1#top",
                "http://example.com:65535"
        };
        String[] invalid = {
                null,
                "",
                "   ",
                "ftp://example.com",
                "javascript:alert(1)",
                "mailto:user@example.com",
                "example.com",
                "http://",
                "https://",
                "https:///path",
                "http:// invalid host",
                "http://example.com:65536",
                "://bad-uri"
        };

        assertAllTrue(valid, Validators::isUrl);
        assertAllFalse(invalid, Validators::isUrl);
    }

    @Test
    void isValidYear_checksBoundariesRelativeToCurrentYear() {
        int currentYear = Year.now().getValue();
        assertAll(
                () -> assertFalse(Validators.isValidYear(Integer.MIN_VALUE)),
                () -> assertFalse(Validators.isValidYear(-2020)),
                () -> assertFalse(Validators.isValidYear(0)),
                () -> assertFalse(Validators.isValidYear(1800)),
                () -> assertTrue(Validators.isValidYear(1801)),
                () -> assertTrue(Validators.isValidYear(2000)),
                () -> assertTrue(Validators.isValidYear(currentYear)),
                () -> assertFalse(Validators.isValidYear(currentYear + 1)),
                () -> assertFalse(Validators.isValidYear(Integer.MAX_VALUE))
        );
    }

    @Test
    void isSalaryRange_coversNullsNegativesEqualityAndOrder() {
        assertAll(
                () -> assertTrue(Validators.isSalaryRange(null, null)),
                () -> assertTrue(Validators.isSalaryRange(BigDecimal.ZERO, null)),
                () -> assertTrue(Validators.isSalaryRange(null, BigDecimal.ZERO)),
                () -> assertTrue(Validators.isSalaryRange(null, new BigDecimal("5000"))),
                () -> assertTrue(Validators.isSalaryRange(BigDecimal.ZERO, BigDecimal.ZERO)),
                () -> assertTrue(Validators.isSalaryRange(new BigDecimal("1000"), new BigDecimal("1000.00"))),
                () -> assertTrue(Validators.isSalaryRange(new BigDecimal("1000"), new BigDecimal("2000.50"))),
                () -> assertFalse(Validators.isSalaryRange(new BigDecimal("-1"), null)),
                () -> assertFalse(Validators.isSalaryRange(null, new BigDecimal("-1"))),
                () -> assertFalse(Validators.isSalaryRange(new BigDecimal("-1"), new BigDecimal("100"))),
                () -> assertFalse(Validators.isSalaryRange(new BigDecimal("100"), new BigDecimal("-1"))),
                () -> assertFalse(Validators.isSalaryRange(new BigDecimal("-500"), new BigDecimal("-100"))),
                () -> assertFalse(Validators.isSalaryRange(new BigDecimal("500"), new BigDecimal("400"))),
                () -> assertFalse(Validators.isSalaryRange(new BigDecimal("500.01"), new BigDecimal("500.00")))
        );
    }
}