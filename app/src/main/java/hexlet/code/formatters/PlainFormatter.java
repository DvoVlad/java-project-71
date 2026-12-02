package hexlet.code.formatters;

import java.util.*;

public class PlainFormatter {
    public static String valueFormatter(Object value) {
        if (value == null) {
            return "null";
        } else if (value instanceof String) {
            return "'" + value + "'";
        } else {
            return value instanceof ArrayList<?> || value instanceof LinkedHashMap<?, ?>
                    ? "[complex value]"
                    : value.toString();
        }
    }

    public static String format(TreeMap<String, List<Object>> diff) {
        StringBuilder sb = new StringBuilder();
        String separator = System.lineSeparator();
        for (var resultPaint : diff.entrySet()) {
            var key = resultPaint.getKey();
            var value = resultPaint.getValue();
            switch ((String) value.get(0)) {
                case "deleted" ->
                        sb.append("Property '")
                                .append(key)
                                .append("' was removed")
                                .append(separator);
                case "changed" -> {
                    String value1 = valueFormatter(value.get(1));
                    String value2 = valueFormatter(value.get(2));
                    sb.append("Property '")
                            .append(key)
                            .append("' was updated. From ")
                            .append(value1)
                            .append(" to ")
                            .append(value2)
                            .append(separator);
                    ;
                }
                case "added" -> {
                    String valueAdded = valueFormatter(value.get(1));
                    sb.append("Property '")
                            .append(key)
                            .append("' was added with value: ")
                            .append(valueAdded)
                            .append(separator);
                }
                case "unchanged" -> {}
                default -> throw new IllegalArgumentException("Unknown type: " + value.get(0));
            }
        }
        if (!sb.isEmpty()) {
            sb.setLength(sb.length() - separator.length());
        }
        return sb.toString();
    }
}
