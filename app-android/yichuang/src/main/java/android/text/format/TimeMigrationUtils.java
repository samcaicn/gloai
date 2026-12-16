package android.text.format;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class TimeMigrationUtils {
    private TimeMigrationUtils() {
    }

    public static String formatMillisWithFixedFormat(long timeMillis) {
        return new TimeFormatter().formatMillisWithFixedFormat(timeMillis);
    }
}
