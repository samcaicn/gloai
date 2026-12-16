package com.bytedance.android.livesdk.utils;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: TimeUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class br {
    private static final SimpleDateFormat a = new SimpleDateFormat("yyyy-MM-dd");
    private static final SimpleDateFormat b = new SimpleDateFormat("HH:mm");
    private static volatile long c = 0;

    private br() {
    }

    public static String a(int i, String str) {
        StringBuilder sb = new StringBuilder();
        if (i <= 0) {
            return "";
        }
        long j = i / 3600;
        long j2 = i - (3600 * j);
        long j3 = j2 / 60;
        long j4 = j2 - (60 * j3);
        if (j < 10) {
            sb.append(Room.USER_FROM_TIMELINE);
        }
        sb.append(j);
        sb.append(str);
        if (j3 < 10) {
            sb.append(Room.USER_FROM_TIMELINE);
        }
        sb.append(j3);
        sb.append(str);
        if (j4 < 10) {
            sb.append(Room.USER_FROM_TIMELINE);
        }
        sb.append(j4);
        return sb.toString();
    }

    public static String a(long j) {
        StringBuilder sb = new StringBuilder();
        long j2 = j / 60;
        long j3 = j - (60 * j2);
        if (j2 < 10) {
            sb.append(Room.USER_FROM_TIMELINE);
        }
        sb.append(j2);
        sb.append(":");
        if (j3 < 10) {
            sb.append(Room.USER_FROM_TIMELINE);
        }
        sb.append(j3);
        return sb.toString();
    }

    public static String b(long j) {
        return a.format(new Date(j));
    }

    public static long a() {
        return System.currentTimeMillis() + c;
    }

    public static void c(long j) {
        c = j;
    }

    public static String d(long j) {
        String valueOf;
        String valueOf2;
        long j2 = j / 60;
        long j3 = j % 60;
        if (j2 < 10) {
            valueOf = Room.USER_FROM_TIMELINE + j2;
        } else {
            valueOf = String.valueOf(j2);
        }
        if (j3 < 10) {
            valueOf2 = Room.USER_FROM_TIMELINE + j3;
        } else {
            valueOf2 = String.valueOf(j3);
        }
        return valueOf + ":" + valueOf2;
    }

    public static String e(long j) {
        StringBuilder sb = new StringBuilder();
        long j2 = j / 60;
        long j3 = j - (60 * j2);
        sb.append(j2);
        sb.append(":");
        if (j3 < 10) {
            sb.append(Room.USER_FROM_TIMELINE);
        }
        sb.append(j3);
        return sb.toString();
    }
}
