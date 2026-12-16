package android.icu.message2;

import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
class OptUtils {
    private OptUtils() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Number asNumber(Object value) {
        if (value instanceof Number) {
            return (Number) value;
        }
        if (value instanceof CharSequence) {
            try {
                return Double.valueOf(Double.parseDouble(value.toString()));
            } catch (NumberFormatException e) {
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Integer getInteger(Map<String, Object> options, String key) {
        Number nrValue;
        Object value = options.get(key);
        if (value == null || (nrValue = asNumber(value)) == null) {
            return null;
        }
        return Integer.valueOf(nrValue.intValue());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getString(Map<String, Object> options, String key, String defaultVal) {
        Object value = options.get(key);
        if (value instanceof CharSequence) {
            return value.toString();
        }
        return defaultVal;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getString(Map<String, Object> options, String key) {
        return getString(options, key, null);
    }
}
