import java.util.HashMap;
import java.util.Map;

public class JsonUtil {

    public static String quote(String value) {
        if (value == null) {
            return "null";
        }
        return '\"' + escape(value) + '\"';
    }

    public static Map<String, String> parseJson(String json) {
        Map<String, String> values = new HashMap<>();
        if (json == null) {
            return values;
        }

        json = json.trim();
        if (json.length() < 2 || json.charAt(0) != '{' || json.charAt(json.length() - 1) != '}') {
            return values;
        }

        int index = 1;
        int length = json.length() - 1;

        while (index < length) {
            index = skipWhitespace(json, index, length);
            if (index >= length) {
                break;
            }

            if (json.charAt(index) != '\"') {
                break;
            }

            int keyStart = ++index;
            StringBuilder keyBuilder = new StringBuilder();
            while (index < length) {
                char ch = json.charAt(index);
                if (ch == '\\') {
                    index++;
                    if (index < length) {
                        keyBuilder.append(json.charAt(index));
                    }
                } else if (ch == '\"') {
                    break;
                } else {
                    keyBuilder.append(ch);
                }
                index++;
            }

            if (index >= length || json.charAt(index) != '\"') {
                break;
            }

            String key = keyBuilder.toString();
            index++;
            index = skipWhitespace(json, index, length);
            if (index >= length || json.charAt(index) != ':') {
                break;
            }

            index++;
            index = skipWhitespace(json, index, length);
            if (index >= length) {
                break;
            }

            String value;
            if (json.charAt(index) == '\"') {
                index++;
                StringBuilder valueBuilder = new StringBuilder();
                while (index < length) {
                    char ch = json.charAt(index);
                    if (ch == '\\') {
                        index++;
                        if (index < length) {
                            valueBuilder.append(json.charAt(index));
                        }
                    } else if (ch == '\"') {
                        break;
                    } else {
                        valueBuilder.append(ch);
                    }
                    index++;
                }
                value = valueBuilder.toString();
                if (index >= length || json.charAt(index) != '\"') {
                    break;
                }
                index++;
            } else {
                int valueStart = index;
                while (index < length) {
                    char ch = json.charAt(index);
                    if (ch == ',') {
                        break;
                    }
                    index++;
                }
                value = json.substring(valueStart, index).trim();
            }

            values.put(key, value);
            index = skipWhitespace(json, index, length);

            if (index < length && json.charAt(index) == ',') {
                index++;
                continue;
            }

            break;
        }

        return values;
    }

    private static int skipWhitespace(String json, int index, int length) {
        while (index < length && Character.isWhitespace(json.charAt(index))) {
            index++;
        }
        return index;
    }

    private static String escape(String text) {
        StringBuilder sb = new StringBuilder();
        for (char ch : text.toCharArray()) {
            switch (ch) {
                case '\"': sb.append("\\\""); break;
                case '\\': sb.append("\\\\"); break;
                case '\b': sb.append("\\b"); break;
                case '\f': sb.append("\\f"); break;
                case '\n': sb.append("\\n"); break;
                case '\r': sb.append("\\r"); break;
                case '\t': sb.append("\\t"); break;
                default: sb.append(ch); break;
            }
        }
        return sb.toString();
    }
}
