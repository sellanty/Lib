import java.util.List;
/**
 * XML Pretty Printer library
 * Formats XML documents with proper indentation
 */
public class XmlPrettyPrinter {
    private String indent = "  ";

    public String format(String xml) {
        if (xml == null || xml.trim().isEmpty()) {
            return xml;
        }

        XmlTokenizer tokenizer = new XmlTokenizer();
        List<Token> tokens = tokenizer.tokenize(xml);

        StringBuilder result = new StringBuilder();
        int level = 0;
        boolean wasTag = false;

        for (int i = 0; i < tokens.size(); i++) {
            Token token = tokens.get(i);
            String value = token.getValue().trim();

            switch (token.getType()) {
                case PROCESSING_INSTRUCTION:
                case DOCTYPE:
                    result.append(token.getValue()).append("\n");
                    wasTag = false;
                    break;

                case COMMENT:
                    addIndent(result, level);
                    result.append(token.getValue()).append("\n");
                    wasTag = false;
                    break;

                case OPEN_TAG:
                    addIndent(result, level);
                    result.append(token.getValue());
                    level++;
                    wasTag = true;
                    break;

                case CLOSE_TAG:
                    level--;
                    if (!wasTag) {
                        addIndent(result, level);
                    }
                    result.append(token.getValue()).append("\n");
                    wasTag = false;
                    break;

                case SELF_CLOSING_TAG:
                    addIndent(result, level);
                    result.append(token.getValue()).append("\n");
                    wasTag = false;
                    break;

                case TEXT:
                    if (!value.isEmpty()) {
                        if (!wasTag) {
                            addIndent(result, level);
                        }
                        result.append(value);
                        if (i + 1 < tokens.size() &&
                                tokens.get(i + 1).getType() == TokenType.CLOSE_TAG) {
                            // текст перед закрывающим тегом
                        } else {
                            result.append("\n");
                        }
                    }
                    wasTag = false;
                    break;

                default:
                    result.append(token.getValue());
                    wasTag = false;
            }
        }

        return result.toString();
    }

    private void addIndent(StringBuilder builder, int level) {
        for (int i = 0; i < level; i++) {
            builder.append(indent);
        }
    }

    public void setIndent(String indent) {
        this.indent = indent;
    }
}