package com.bytedance.android.live.core.utils;

import android.content.Context;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* compiled from: TimeUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class at {

    /* renamed from: a, reason: collision with root package name */
    private static final SimpleDateFormat f3615a = new SimpleDateFormat("yyyy-MM-dd");

    /* renamed from: b, reason: collision with root package name */
    private static final SimpleDateFormat f3616b = new SimpleDateFormat("yyyy.MM.dd HH:mm:ss");

    /* renamed from: c, reason: collision with root package name */
    private static final SimpleDateFormat f3617c = new SimpleDateFormat("MM月dd日");
    private static final SimpleDateFormat d = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    private static final SimpleDateFormat e = new SimpleDateFormat("HH:mm");

    public static String a(long j) {
        StringBuilder sb = new StringBuilder();
        long j2 = j / 3600000;
        long j3 = (j - (3600000 * j2)) / 60000;
        if (j2 > 0) {
            sb.append(j2);
            sb.append(an.a(ZeusTransformUtils.mapRes(R.plurals.ttlive_core_time_hour, "plurals", "ttlive_core_time_hour"), (int) j2));
        }
        if (j3 > 0) {
            sb.append(j3);
            sb.append(an.a(ZeusTransformUtils.mapRes(R.plurals.ttlive_core_time_minute, "plurals", "ttlive_core_time_minute"), (int) j3));
        }
        if (sb.length() == 0) {
            sb.append(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_core_less_than_one_minute, "string", "ttlive_core_less_than_one_minute")));
        }
        return sb.toString();
    }

    public static String a() {
        return f3615a.format(new Date());
    }

    public static String a(Context context, long j) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        long currentTimeMillis = System.currentTimeMillis() - j;
        if (currentTimeMillis <= 60000) {
            return context2.getString(ZeusTransformUtils.mapRes(R.string.ttlive_core_just_now, "string", "ttlive_core_just_now"));
        }
        if (currentTimeMillis <= 3600000) {
            int i = (int) (currentTimeMillis / 60000);
            return ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getQuantityString(ZeusTransformUtils.mapRes(R.plurals.ttlive_core_minutes_ago, "plurals", "ttlive_core_minutes_ago"), i, Integer.valueOf(i));
        }
        if (currentTimeMillis <= 86400000) {
            int i2 = (int) (currentTimeMillis / 3600000);
            return ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getQuantityString(ZeusTransformUtils.mapRes(R.plurals.ttlive_core_hours_ago, "plurals", "ttlive_core_hours_ago"), i2, Integer.valueOf(i2));
        }
        return f3615a.format(new Date(j));
    }

    public static boolean b(long j) {
        SimpleDateFormat simpleDateFormat = f3615a;
        return simpleDateFormat.format(new Date(j)).equals(simpleDateFormat.format(new Date()));
    }

    public static boolean a(long j, long j2) {
        SimpleDateFormat simpleDateFormat = f3615a;
        return simpleDateFormat.format(new Date(j)).equals(simpleDateFormat.format(new Date(j2)));
    }

    public static String a(int i) {
        int i2 = i / 3600000;
        int i3 = (i % 3600000) / 60000;
        int i4 = (i % 60000) / 1000;
        return i2 == 0 ? String.format(Locale.getDefault(), "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.CHINA, "%02d:%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
    }

    public static String b(int i) {
        return String.format(Locale.CHINA, "%02d:%02d:%02d", Integer.valueOf(i / 3600000), Integer.valueOf((i % 3600000) / 60000), Integer.valueOf((i % 60000) / 1000));
    }

    public static long b() {
        return System.nanoTime() / 1000000;
    }

    public static String c(long j) {
        return f3617c.format(Long.valueOf(j));
    }

    public static String a(String str) throws ParseException {
        return e.format(d.parse(str));
    }

    public static long b(String str) throws ParseException {
        return d.parse(str).getTime();
    }
}
