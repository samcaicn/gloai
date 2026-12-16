package libcore.icu;

import android.icu.text.TimeZoneNames;
import com.android.icu.text.TimeZoneNamesNative;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import libcore.util.BasicLruCache;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class TimeZoneNames {
    private static final int LONG_NAME = 1;
    private static final int LONG_NAME_DST = 3;
    private static final int NAME_COUNT = 5;
    private static final int OLSON_NAME = 0;
    private static final int SHORT_NAME = 2;
    private static final int SHORT_NAME_DST = 4;
    private static final String[] availableTimeZoneIds = TimeZone.getAvailableIDs();
    private static final ZoneStringsCache cachedZoneStrings = new ZoneStringsCache();
    private static final Comparator<String[]> ZONE_STRINGS_COMPARATOR = new Comparator<String[]>() { // from class: libcore.icu.TimeZoneNames.1
        @Override // java.util.Comparator
        public int compare(String[] lhs, String[] rhs) {
            return lhs[0].compareTo(rhs[0]);
        }
    };

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    private static class ZoneStringsCache extends BasicLruCache<Locale, String[][]> {
        public ZoneStringsCache() {
            super(5);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // libcore.util.BasicLruCache
        public String[][] create(Locale locale) {
            long start = System.nanoTime();
            long nativeStart = System.nanoTime();
            String[][] result = TimeZoneNamesNative.getFilledZoneStrings(locale, TimeZoneNames.availableTimeZoneIds);
            long nativeEnd = System.nanoTime();
            addOffsetStrings(result);
            internStrings(result);
            long end = System.nanoTime();
            long nativeDuration = TimeUnit.NANOSECONDS.toMillis(nativeEnd - nativeStart);
            long duration = TimeUnit.NANOSECONDS.toMillis(end - start);
            System.logI("Loaded time zone names for \"" + locale + "\" in " + duration + "ms (" + nativeDuration + "ms in ICU)");
            return result;
        }

        private void addOffsetStrings(String[][] result) {
            for (int i = 0; i < result.length; i++) {
                TimeZone tz = null;
                for (int j = 1; j < 5; j++) {
                    if (result[i][j] == null) {
                        if (tz == null) {
                            tz = TimeZone.getTimeZone(result[i][0]);
                        }
                        int offsetMillis = tz.getRawOffset();
                        if (j == 3 || j == 4) {
                            offsetMillis += tz.getDSTSavings();
                        }
                        result[i][j] = TimeZone.createGmtOffsetString(true, true, offsetMillis);
                    }
                }
            }
        }

        private void internStrings(String[][] result) {
            HashMap<String, String> internTable = new HashMap<>();
            for (int i = 0; i < result.length; i++) {
                for (int j = 1; j < 5; j++) {
                    String original = result[i][j];
                    String nonDuplicate = internTable.get(original);
                    if (nonDuplicate == null) {
                        internTable.put(original, original);
                    } else {
                        result[i][j] = nonDuplicate;
                    }
                }
            }
        }
    }

    private TimeZoneNames() {
    }

    public static String getDisplayName(String[][] zoneStrings, String id, boolean daylight, int style) {
        String[] needle = {id};
        int index = Arrays.binarySearch(zoneStrings, needle, ZONE_STRINGS_COMPARATOR);
        if (index >= 0) {
            String[] row = zoneStrings[index];
            return daylight ? style == 1 ? row[3] : row[4] : style == 1 ? row[1] : row[2];
        }
        return null;
    }

    public static String[][] getZoneStrings(Locale locale) {
        if (locale == null) {
            locale = Locale.getDefault();
        }
        return cachedZoneStrings.get(locale);
    }

    public static void getDisplayNames(android.icu.text.TimeZoneNames timeZoneNames, String tzId, TimeZoneNames.NameType[] nameTypes, long date, String[] names, int namesOffset) {
        for (int i = 0; i < nameTypes.length; i++) {
            TimeZoneNames.NameType nameType = nameTypes[i];
            names[namesOffset + i] = timeZoneNames.getDisplayName(tzId, nameType, date);
        }
    }
}
