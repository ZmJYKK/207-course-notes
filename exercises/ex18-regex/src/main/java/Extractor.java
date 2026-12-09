import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Finds course codes and masks email addresses within a passage of text. */
public class Extractor {

  /**
   * Matches a UofT-style course code: three letters, three digits, then a
   * campus/session suffix such as {@code H1F} — a letter, a digit, and a letter.
   * The parentheses make the three digits a <em>capturing group</em>, which
   * {@link #findCourseNumbers(String)} can pull out with {@code group(1)}.
   */
  private static final Pattern COURSE_CODE = Pattern.compile("[A-Z]{3}(\\d{3})[A-Z]\\d[A-Z]");

  /**
   * Matches a simple email address: one or more "local" characters (letters,
   * digits, or any of {@code . _ % + -}), an {@code @}, a domain of
   * letters/digits/{@code . -}, then a {@code .} and a top-level domain of at
   * least two letters. This is the same shape as {@code Validators.isEmail}.
   */
  private static final Pattern EMAIL =
      Pattern.compile("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");

  /** The text used to replace each email address found by {@link #maskEmails(String)}. */
  private static final String MASK = "***";

  /**
   * Finds every course code appearing anywhere in {@code text}, in the order they
   * appear. For example, the text {@code "Take CSC207H1F before CSC236H1S."}
   * yields {@code ["CSC207H1F", "CSC236H1S"]}.
   *
   * @param text the text to search; may contain any number of course codes
   * @return the course codes found, or an empty list if there are none (never null)
   */
  public static List<String> findCourseCodes(String text) {
    List<String> results = new ArrayList<>();
    Matcher matcher = COURSE_CODE.matcher(text);
    while (matcher.find()) {
      results.add(matcher.group());
    }
    return results;
  }

  /**
   * Finds just the three-digit number of every course code in {@code text}, in the
   * order they appear. For example, {@code "Take CSC207H1F before CSC236H1S."}
   * yields {@code ["207", "236"]}.
   *
   * @param text the text to search
   * @return the course numbers found, or an empty list if there are none (never null)
   */
  public static List<String> findCourseNumbers(String text) {
    List<String> results = new ArrayList<>();
    Matcher matcher = COURSE_CODE.matcher(text);
    while (matcher.find()) {
      results.add(matcher.group(1));
    }
    return results;
  }

  /**
   * Returns {@code text} with every email address replaced by {@code ***}. Text
   * that is not an email address is left exactly as it was, and text containing no
   * email addresses is returned unchanged.
   *
   * @param text the text to mask
   * @return the text with each email address replaced by {@code ***}
   */
  public static String maskEmails(String text) {
    return EMAIL.matcher(text).replaceAll(MASK);
  }
}
