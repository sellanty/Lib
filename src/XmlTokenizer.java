import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

//
public class XmlTokenizer {
    private static final Pattern XML_PATTERN = Pattern.compile(
            "(?s)<(!--.*?-->)|(<\\?.*?\\?>)|(<!DOCTYPE.*?>)|(</[^>]+>)|(<[^>]+/>)|(<[^>]+>)|([^<]+)"
    );

    public List<Token> tokenize(String xml) {
        List<Token> tokens = new ArrayList<>();
        Matcher matcher = XML_PATTERN.matcher(xml);

        while (matcher.find()) {
            String value = matcher.group();
            TokenType type = determineTokenType(value, matcher);
            tokens.add(new Token(type, value));
        }

        return tokens;
    }

    private TokenType determineTokenType(String value, Matcher matcher) {
        if (matcher.group(1) != null) return TokenType.COMMENT;
        if (matcher.group(2) != null) return TokenType.PROCESSING_INSTRUCTION;
        if (matcher.group(3) != null) return TokenType.DOCTYPE;
        if (matcher.group(4) != null) return TokenType.CLOSE_TAG;
        if (matcher.group(5) != null) return TokenType.SELF_CLOSING_TAG;
        if (matcher.group(6) != null) return TokenType.OPEN_TAG;
        if (matcher.group(7) != null) return TokenType.TEXT;
        return TokenType.INVALID;
    }
}