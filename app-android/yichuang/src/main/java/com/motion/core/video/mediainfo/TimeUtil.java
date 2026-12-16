package com.motion.core.video.mediainfo;

import java.util.Calendar;
import java.util.TimeZone;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class TimeUtil {
    private static final int DATE = 1;
    private static final int HOUR_OF_DAY = 0;
    private static final int MINUTE = 0;
    private static final int MONTH = 1;
    public static final long MOV_TIME_OFFSET;
    private static final int SECOND = 0;
    private static final long THOUSAND = 1000;
    private static final int UNIX_EPOCH_TO_MP4_TIME_DELTA_SECONDS = 2082844800;
    private static final int YEAR = 1904;

    static {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT"));
        calendar.set(YEAR, 1, 1, 0, 0, 0);
        calendar.set(14, 0);
        MOV_TIME_OFFSET = calendar.getTimeInMillis();
    }

    public static long fromMovTime(int movSec) {
        return (NioUtil.unsignedInt(movSec) * 1000) + MOV_TIME_OFFSET;
    }

    public static int toMovTime(long millis) {
        return (int) ((millis - MOV_TIME_OFFSET) / 1000);
    }

    public static long unixTimeToMp4TimeSeconds(long unixTimestampMs) {
        return (unixTimestampMs / 1000) + 2082844800;
    }

    public static long mp4TimeSecondsToUnixTime(long mp4TimeSeconds) {
        return (mp4TimeSeconds - 2082844800) * 1000;
    }
}
