package libcore.icu;

import dalvik.bytecode.Opcodes;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DateFormat;
import java.util.Formatter;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class DateIntervalFormat {
    private static final int FORMAT_12HOUR = 64;
    private static final int FORMAT_24HOUR = 128;
    private static final int FORMAT_SHOW_TIME = 1;

    private DateIntervalFormat() {
    }

    public static String formatDateRange(long startMs, long endMs, int flags, String olsonId) {
        Method m = getFrameworksDateIntervaFormatMethod();
        if (m != null) {
            try {
                return (String) m.invoke(null, Long.valueOf(startMs), Long.valueOf(endMs), Integer.valueOf(flags), olsonId);
            } catch (IllegalAccessException | InvocationTargetException e) {
                return null;
            }
        }
        Method m2 = getDateUtilsMethod();
        if (m2 == null) {
            return null;
        }
        if ((flags & Opcodes.OP_OR_LONG_2ADDR) == 1) {
            try {
                if (DateFormat.is24Hour != null && !DateFormat.is24Hour.booleanValue()) {
                    flags |= 64;
                }
                flags |= 128;
            } catch (IllegalAccessException | InvocationTargetException e2) {
                return null;
            }
        }
        Formatter formatter = new Formatter();
        m2.invoke(null, null, formatter, Long.valueOf(startMs), Long.valueOf(endMs), Integer.valueOf(flags), olsonId);
        return formatter.toString();
    }

    private static Method getFrameworksDateIntervaFormatMethod() {
        try {
            Class<?> cls = Class.forName("android.text.format.DateIntervalFormat");
            Method m = cls.getDeclaredMethod("formatDateRange", Long.TYPE, Long.TYPE, Integer.TYPE, String.class);
            m.setAccessible(true);
            return m;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            return null;
        }
    }

    private static Method getDateUtilsMethod() {
        try {
            Class<?> cls = Class.forName("android.text.format.DateUtils");
            Method m = cls.getMethod("formatDateRange", Class.forName("android.content.Context"), Formatter.class, Long.TYPE, Long.TYPE, Integer.TYPE, String.class);
            return m;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            return null;
        }
    }
}
