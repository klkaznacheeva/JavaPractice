import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class JsonSerializer {

    public static String toJson(Object obj) {
        if (obj == null) return "null";

        Class<?> clazz = obj.getClass();
        List<String> pairs = new ArrayList<>();

        for (Class<?> c = clazz; c != null; c = c.getSuperclass()) {
            for (Field f : c.getDeclaredFields()) {
                JsonField ann = f.getAnnotation(JsonField.class);
                if (ann == null) continue;

                String jsonName = ann.name();
                f.setAccessible(true);

                Object valueObj;
                try {
                    valueObj = f.get(obj);
                } catch (IllegalAccessException e) {
                    continue;
                }

                String jsonValue = serializeValue(valueObj);
                pairs.add("\"" + jsonName + "\":" + jsonValue);
            }
        }

        return "{" + String.join(", ", pairs) + "}";
    }

    private static String serializeValue(Object value) {
        if (value == null) return "null";

        Class<?> t = value.getClass();

        if (value instanceof Number || value instanceof Boolean) {
            return String.valueOf(value);
        }

        if (t.isEnum()) {
            return quote(((Enum<?>) value).name());
        }
        if (value instanceof String) {
            return quote(escape((String) value));
        }
        if (value instanceof Character) {
            return quote(escape(String.valueOf(value)));
        }

        if (t.isArray()) {
            int len = java.lang.reflect.Array.getLength(value);
            List<String> items = new ArrayList<>();
            for (int i = 0; i < len; i++) {
                Object el = java.lang.reflect.Array.get(value, i);
                items.add(serializeValue(el));
            }
            return "[" + String.join(", ", items) + "]";
        }

        if (value instanceof Iterable<?>) {
            List<String> items = new ArrayList<>();
            for (Object el : (Iterable<?>) value) {
                items.add(serializeValue(el));
            }
            return "[" + String.join(", ", items) + "]";
        }

        return quote(escape(value.toString()));
    }

    private static String quote(String s) {
        return "\"" + s + "\"";
    }

    private static String escape(String s) {
        StringBuilder sb = new StringBuilder(s.length() + 16);
        for (char ch : s.toCharArray()) {
            switch (ch) {
                case '\"': sb.append("\\\""); break;
                case '\\': sb.append("\\\\"); break;
                case '\b': sb.append("\\b");  break;
                case '\f': sb.append("\\f");  break;
                case '\n': sb.append("\\n");  break;
                case '\r': sb.append("\\r");  break;
                case '\t': sb.append("\\t");  break;
                default:
                    if (ch < 0x20) {
                        sb.append(String.format("\\u%04x", (int) ch));
                    } else {
                        sb.append(ch);
                    }
            }
        }
        return sb.toString();
    }
}
