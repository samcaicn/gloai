package org.apache.a.a.a;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Serializable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* compiled from: TimeStamp.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class e implements Serializable, Comparable<e> {
    private final long a;
    private DateFormat b;

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(e eVar) {
        return a((e) ZeusTransformUtils.preCheckCast(eVar, e.class, "com.byted.broadcast.lite"));
    }

    public e(long j) {
        this.a = j;
    }

    public long a() {
        return this.a;
    }

    public long b() {
        return a(this.a);
    }

    public Date c() {
        return new Date(a(this.a));
    }

    public static long a(long j) {
        long j2 = (j >>> 32) & 4294967295L;
        return (j2 * 1000) + ((2147483648L & j2) == 0 ? 2085978496000L : -2208988800000L) + Math.round(((j & 4294967295L) * 1000.0d) / 4.294967296E9d);
    }

    public static e b(long j) {
        return new e(c(j));
    }

    public static e d() {
        return b(System.currentTimeMillis());
    }

    public static long c(long j) {
        boolean z = j < 2085978496000L;
        long j2 = j - (z ? -2208988800000L : 2085978496000L);
        long j3 = j2 / 1000;
        long j4 = ((j2 % 1000) * 4294967296L) / 1000;
        if (z) {
            j3 |= 2147483648L;
        }
        return j4 | (j3 << 32);
    }

    public int hashCode() {
        long j = this.a;
        return (int) (j ^ (j >>> 32));
    }

    public boolean equals(Object obj) {
        return ZeusTransformUtils.instanceOf(obj, e.class) && this.a == ((e) ZeusTransformUtils.preCheckCast(obj, e.class, "com.byted.broadcast.lite")).a();
    }

    public String toString() {
        return d(this.a);
    }

    private static void a(StringBuilder sb, long j) {
        String hexString = Long.toHexString(j);
        for (int length = hexString.length(); length < 8; length++) {
            sb.append('0');
        }
        sb.append(hexString);
    }

    public static String d(long j) {
        StringBuilder sb = new StringBuilder();
        a(sb, (j >>> 32) & 4294967295L);
        sb.append('.');
        a(sb, j & 4294967295L);
        return sb.toString();
    }

    public String e() {
        if (this.b == null) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, MMM dd yyyy HH:mm:ss.SSS", Locale.US);
            this.b = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getDefault());
        }
        return this.b.format(c());
    }

    public int a(e eVar) {
        long j = this.a;
        long j2 = eVar.a;
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }
}
