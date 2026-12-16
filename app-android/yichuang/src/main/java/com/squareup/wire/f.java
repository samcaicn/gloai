package com.squareup.wire;

import com.ss.android.ugc.dex.maindexslimming.annotation.MainDexIgnore;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;

/* compiled from: ProtoWriter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class f {
    private final g.d a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long b(long j) {
        return (j >> 63) ^ (j << 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int c(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long c(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int d(int i) {
        return (i >> 31) ^ (i << 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int e(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    private static int b(int i, a aVar) {
        return (i << 3) | aVar.f160e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(int i) {
        return c(b(i, a.VARINT));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(String str) {
        int i;
        int length = str.length();
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            char charAt = str.charAt(i2);
            if (charAt >= 128) {
                if (charAt < 2048) {
                    i3 += 2;
                } else if (charAt < 55296 || charAt > 57343) {
                    i3 += 3;
                } else if (charAt <= 56319 && (i = i2 + 1) < length && str.charAt(i) >= 56320 && str.charAt(i) <= 57343) {
                    i3 += 4;
                    i2 = i;
                }
                i2++;
            }
            i3++;
            i2++;
        }
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(int i) {
        if (i >= 0) {
            return c(i);
        }
        return 10;
    }

    public f(g.d dVar) {
        this.a = (g.d) ZeusTransformUtils.wrapperContextForParams(dVar, g.d.class, "com.byted.broadcast.lite");
    }

    public void a(g.f fVar) throws IOException {
        this.a.b(fVar);
    }

    public void b(String str) throws IOException {
        this.a.b(str);
    }

    public void a(int i, a aVar) throws IOException {
        g(b(i, aVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(int i) throws IOException {
        if (i >= 0) {
            g(i);
        } else {
            d(i);
        }
    }

    public void g(int i) throws IOException {
        while ((i & (-128)) != 0) {
            this.a.k((i & 127) | MainDexIgnore.IGNORE_METHODS_STATIC);
            i >>>= 7;
        }
        this.a.k(i);
    }

    public void d(long j) throws IOException {
        while (((-128) & j) != 0) {
            this.a.k((((int) j) & 127) | MainDexIgnore.IGNORE_METHODS_STATIC);
            j >>>= 7;
        }
        this.a.k((int) j);
    }

    public void h(int i) throws IOException {
        this.a.h(i);
    }

    public void e(long j) throws IOException {
        this.a.o(j);
    }
}
