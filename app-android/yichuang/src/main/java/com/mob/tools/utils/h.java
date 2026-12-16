package com.mob.tools.utils;

import android.os.Parcelable;
import com.mob.MobSDK;
import com.mob.commons.m;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class h {
    private static final String a = m.a("006[bdbiddbfba4f");
    private static volatile h b;
    private SharePrefrenceHelper c;

    private h() {
        if (this.c == null) {
            SharePrefrenceHelper sharePrefrenceHelper = new SharePrefrenceHelper(MobSDK.getContext());
            this.c = sharePrefrenceHelper;
            sharePrefrenceHelper.open(a, 1, m.a("016b*dd^aFbacdKd3dffhfbgifffdfchdfjfg"));
        }
    }

    public static h a() {
        if (b == null) {
            synchronized (h.class) {
                if (b == null) {
                    b = new h();
                }
            }
        }
        return b;
    }

    public String b(String str, String str2) {
        return this.c.getStringThrowable(str, str2);
    }

    public long c(String str) {
        return this.c.getLong(str);
    }

    public long d(String str) {
        return this.c.getLongThrowable(str);
    }

    public int e(String str) {
        return this.c.getInt(str);
    }

    public double f(String str) {
        return this.c.getDoubleThrowable(str);
    }

    public Object g(String str) {
        return this.c.getThrowable(str);
    }

    public void h(String str) {
        this.c.remove(str);
    }

    public boolean b(String str) {
        return this.c.getBooleanThrowable(str);
    }

    public <T extends Parcelable> List<T> c(String str, Class<T> cls) {
        return this.c.getParcelListThrowable(str, cls);
    }

    public <T extends Parcelable> T[] d(String str, Class<T> cls) {
        return (T[]) this.c.getParcelArrayThrowable(str, cls);
    }

    public int b(String str, int i) {
        return this.c.getIntThrowable(str, i);
    }

    public <T extends Parcelable> Map<String, T> b(String str, Class<T> cls) {
        return this.c.getParcelMapThrowable(str, cls);
    }

    public Object b(String str, Object obj) {
        return this.c.getThrowable(str, obj);
    }

    public void a(String str, String str2) {
        this.c.putString(str, str2);
    }

    public void a(String str, String str2, long j) {
        this.c.putString(str, str2, j);
    }

    public String a(String str) {
        return this.c.getStringThrowable(str);
    }

    public void a(String str, Boolean bool) {
        this.c.putBoolean(str, bool);
    }

    public void a(String str, Boolean bool, long j) {
        this.c.putBoolean(str, bool, j);
    }

    public boolean a(String str, boolean z) {
        return this.c.getBooleanThrowable(str, z);
    }

    public void a(String str, Long l) {
        this.c.putLong(str, l);
    }

    public void a(String str, Long l, long j) {
        this.c.putLong(str, l, j);
    }

    public long a(String str, long j) {
        return this.c.getLongThrowable(str, j);
    }

    public void a(String str, Integer num) {
        this.c.putInt(str, num);
    }

    public void a(String str, Integer num, long j) {
        this.c.putInt(str, num, j);
    }

    public int a(String str, int i) {
        return this.c.getInt(str, i);
    }

    public void a(String str, Double d) {
        this.c.putDouble(str, d);
    }

    public void a(String str, Double d, long j) {
        this.c.putDouble(str, d, j);
    }

    public double a(String str, double d) {
        return this.c.getDoubleThrowable(str, d);
    }

    public void a(String str, Parcelable parcelable) {
        this.c.putParcel(str, parcelable);
    }

    public void a(String str, Parcelable parcelable, long j) {
        this.c.putParcel(str, parcelable, j);
    }

    public <T extends Parcelable> T a(String str, Class<T> cls) {
        return (T) this.c.getParcelThrowable(str, cls);
    }

    public <T> T a(String str, Class<T> cls, T t) {
        return (T) this.c.getParcelThrowable(str, cls, t);
    }

    public <T extends Parcelable> void a(String str, Map<String, T> map) {
        this.c.putParcelMap(str, map);
    }

    public <T extends Parcelable> void a(String str, Map<String, T> map, long j) {
        this.c.putParcelMap(str, map, j);
    }

    public <T extends Parcelable> Map<String, T> a(String str, Class<T> cls, Map<String, T> map) {
        return this.c.getParcelMapThrowable(str, cls, map);
    }

    public <T extends Parcelable> void a(String str, List<T> list) {
        this.c.putParcelList(str, list);
    }

    public <T extends Parcelable> void a(String str, List<T> list, long j) {
        this.c.putParcelList(str, list, j);
    }

    public <T extends Parcelable> List<T> a(String str, Class<T> cls, List<T> list) {
        return this.c.getParcelListThrowable(str, cls, list);
    }

    public <T extends Parcelable> void a(String str, T[] tArr) {
        this.c.putParcelArray(str, tArr);
    }

    public <T extends Parcelable> void a(String str, T[] tArr, long j) {
        this.c.putParcelArray(str, tArr, j);
    }

    public <T extends Parcelable> T[] a(String str, Class<T> cls, T[] tArr) {
        return (T[]) this.c.getParcelArrayThrowable(str, cls, tArr);
    }

    public void a(String str, Object obj) {
        this.c.put(str, obj);
    }

    public void a(String str, Object obj, long j) {
        this.c.put(str, obj, j);
    }
}
