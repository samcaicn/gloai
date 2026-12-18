package com.apm.insight.log.a_;

import android.content.Context;
import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static final int f750a = d.f762a.a();

    /* renamed from: b, reason: collision with root package name */
    private static final int f751b = g.f771a.a();

    /* renamed from: c, reason: collision with root package name */
    private static final int f752c = e.f765a.a();
    private static final int d = c.f760b.a();
    private static final int e = glide.f769b.a();
    private static final int f = EnumC0047a.f754b.a();
    private static final ArrayList<String> g = new ArrayList<>();
    private static boolean h = false;
    private Context i;
    private int j;
    private String k;
    private String l;
    private int m;
    private int n;
    private String o = null;
    private String p;
    private long q;

    private static native long a(int i, boolean z, String str, String str2, int i2, int i3, int i4, String str3, int i5, int i6, String str4, int i7, int i8, int i9, int i10, int i11, int i12, String str5);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void a(long j);

    private static native void a(long j, int i);

    private static native void a(long j, int i, String str, String str2);

    private static native void a(long j, int i, String str, String str2, long j2, long j3);

    private static native void a(long j, boolean z);

    private static native void b(long j);

    private static native void b(long j, int i);

    private static native void c(long j);

    private static native void d(long j);

    private static native long s();

    private static native long t();

    private static native long u();

    private static native long v();

    public static synchronized void a(com.apm.insight.log.a_.e eVar) {
        synchronized (a.class) {
            com.apm.insight.log.a_.e eVar2 = (com.apm.insight.log.a_.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.apm.insight.log.a_.e.class, "com.byted.broadcast.lite");
            if (h) {
                return;
            }
            eVar2.c();
            h = true;
        }
    }

    public a(Context context, int i, boolean z, String str, String str2, int i2, int i3, int i4, String str3, int i5, int i6, String str4, int i7, int i8, int i9, int i10, int i11, int i12, String str5) {
        this.i = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.j = i;
        this.k = str2;
        this.l = str3;
        this.m = i5;
        this.n = i6 / i5;
        this.p = str;
        this.q = a(i, z, str, str2, i2, i3, i4, str3, i5, i6, str4, i7, i8, i9, i10, i11, i12, str5);
    }

    public final void a() {
        synchronized (this) {
            if (this.q != 0) {
                this.i = ZeusTransformUtils.wrapperContext((Object) null, "com.byted.broadcast.lite");
                this.j = 6;
                d(this.q);
                this.q = 0L;
            }
        }
    }

    public final void finalize() throws Throwable {
        try {
            super.finalize();
        } finally {
            a();
        }
    }

    public final void a(int i, String str, String str2) {
        long j = this.q;
        if (j == 0 || i < this.j || str == null || str2 == null) {
            return;
        }
        a(j, i, str, str2);
    }

    public final void a(int i, String str, String str2, long j, long j2) {
        long j3 = this.q;
        if (j3 == 0 || i < this.j || str == null || str2 == null) {
            return;
        }
        a(j3, i, str, str2, j, j2);
    }

    public final void b() {
        long j = this.q;
        if (j != 0) {
            b(j);
        }
    }

    public final void c() {
        long j = this.q;
        if (j != 0) {
            c(j);
        }
    }

    public final void a(int i) {
        long j = this.q;
        if (j != 0) {
            a(j, i);
        }
    }

    public final void b(int i) {
        this.j = i;
        long j = this.q;
        if (j != 0) {
            b(j, i);
        }
    }

    public final void a(String str, String str2) {
        a(0, str, str2);
    }

    public final void b(String str, String str2) {
        a(1, str, str2);
    }

    public final void c(String str, String str2) {
        a(2, str, str2);
    }

    public final void d(String str, String str2) {
        a(3, str, str2);
    }

    public final void e(String str, String str2) {
        a(4, str, str2);
    }

    public final File[] a(long j, long j2) {
        if (this.o == null) {
            String b2 = com.apm.insight.log.c.b();
            this.o = b2;
            if (b2 == null) {
                return new File[0];
            }
        }
        return com.apm.insight.log.a_.b.a(this.k, this.o, this.p, j, j2, -1);
    }

    public final File[] a(String str, long j, long j2) {
        return a((String) null, this.p, j, j2);
    }

    public final File[] a(String str, String str2, long j, long j2) {
        return com.apm.insight.log.a_.b.a(this.k, str, str2, j, j2, -1);
    }

    public final File[] a(boolean z, long j, long j2, int i) {
        if (z) {
            String str = this.o;
            r0 = str != null ? str : null;
            if (r0 == null) {
                r0 = com.apm.insight.log.c.b();
            }
            if (r0 == null) {
                return new File[0];
            }
        }
        return com.apm.insight.log.a_.b.a(this.k, r0, null, j, j2, i);
    }

    public static HashMap<String, String> d() {
        return com.apm.insight.log.a_.b.a();
    }

    public final long e() {
        return this.q;
    }

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d {

        /* renamed from: c, reason: collision with root package name */
        private final int f764c;

        /* renamed from: b, reason: collision with root package name */
        private static d f763b = new d("SPEED", 0, 0);

        /* renamed from: a, reason: collision with root package name */
        public static final d f762a = new d("SAFE", 1, 1);

        private d(String str, int i, int i2) {
            this.f764c = i2;
        }

        final int a() {
            return this.f764c;
        }
    }

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class g {

        /* renamed from: a, reason: collision with root package name */
        public static final g f771a = new g("RAW", 0, 0);

        /* renamed from: b, reason: collision with root package name */
        private static g f772b = new g("ISO_8601", 1, 1);

        /* renamed from: c, reason: collision with root package name */
        private final int f773c;

        private g(String str, int i, int i2) {
            this.f773c = i2;
        }

        final int a() {
            return this.f773c;
        }
    }

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e {

        /* renamed from: a, reason: collision with root package name */
        public static final e f765a = new e("DEFAULT", 0, 0);

        /* renamed from: b, reason: collision with root package name */
        public static final e f766b = new e("LEGACY", 1, 1);

        /* renamed from: c, reason: collision with root package name */
        private final int f767c;

        private e(String str, int i, int i2) {
            this.f767c = i2;
        }

        final int a() {
            return this.f767c;
        }
    }

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c {
        private final int d;

        /* renamed from: a, reason: collision with root package name */
        public static final c f759a = new c("NONE", 0, 0);

        /* renamed from: c, reason: collision with root package name */
        private static c f761c = new c("ZLIB", 1, 1);

        /* renamed from: b, reason: collision with root package name */
        public static final c f760b = new c("ZSTD", 2, 2);

        private c(String str, int i, int i2) {
            this.d = i2;
        }

        final int a() {
            return this.d;
        }
    }

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f {

        /* renamed from: a, reason: collision with root package name */
        public static final f f768a = new f("NONE", 0, 0);

        /* renamed from: b, reason: collision with root package name */
        public static final f f769b = new f("TEA_16", 1, 1);

        /* renamed from: c, reason: collision with root package name */
        private static f f770c = new f("TEA_32", 2, 2);
        private static f d = new f("TEA_64", 3, 3);
        private final int e;

        private f(String str, int i, int i2) {
            this.e = i2;
        }

        final int a() {
            return this.e;
        }
    }

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* renamed from: com.apm.insight.log.a_.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class EnumC0047a {

        /* renamed from: a, reason: collision with root package name */
        public static final EnumC0047a f753a = new EnumC0047a("NONE", 0, 0);

        /* renamed from: b, reason: collision with root package name */
        public static final EnumC0047a f754b = new EnumC0047a("EC_SECP256K1", 1, 1);

        /* renamed from: c, reason: collision with root package name */
        private static EnumC0047a f755c = new EnumC0047a("EC_SECP256R1", 2, 2);
        private final int d;

        private EnumC0047a(String str, int i, int i2) {
            this.d = i2;
        }

        final int a() {
            return this.d;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private Context f756a;

        /* renamed from: b, reason: collision with root package name */
        private int f757b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f758c;
        private String d;
        private String e;
        private int f;
        private int g;
        private int h;
        private String i;
        private int j;
        private int k;
        private String l;
        private int m;
        private int n;
        private int o;
        private int p;
        private int q;
        private int r;
        private String s;

        public b(Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.f757b = 0;
            this.f758c = false;
            this.d = null;
            this.e = null;
            this.f = 2097152;
            this.g = 20971520;
            this.h = 7;
            this.i = null;
            this.j = 65536;
            this.k = 196608;
            this.l = null;
            this.m = a.f750a;
            this.n = a.f751b;
            this.o = a.f752c;
            this.p = a.d;
            this.q = a.e;
            this.r = a.f;
            this.s = "44817d17adcfd1bc735c022b368acfe0465c4bdbc5c77ca8efd6b578dad1177a65f83813d3f3da839778719efbb83d982737c55597b1a074f105d828a8163b42";
            Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            this.f756a = ZeusTransformUtils.wrapperContext(context3 != null ? context3 : context2, "com.byted.broadcast.lite");
        }

        public final b a(int i) {
            this.f757b = i;
            return this;
        }

        public final b a(boolean z) {
            this.f758c = z;
            return this;
        }

        public final b a(String str) {
            if (!TextUtils.isEmpty(str)) {
                if (str.contains("-")) {
                    str = str.replace("-", "");
                }
                if (str.contains("_")) {
                    str = str.replace("_", "");
                }
                if (!TextUtils.isEmpty(str)) {
                    this.d = str;
                }
            }
            return this;
        }

        public final b b(String str) {
            this.e = str;
            return this;
        }

        public final b b(int i) {
            this.f = i;
            return this;
        }

        public final b c(int i) {
            this.g = i;
            return this;
        }

        public final b d(int i) {
            this.h = i;
            return this;
        }

        public final b c(String str) {
            this.i = str;
            return this;
        }

        public final b e(int i) {
            this.j = i;
            return this;
        }

        public final b f(int i) {
            this.k = i;
            return this;
        }

        public final b a(d dVar) {
            this.m = dVar.a();
            return this;
        }

        public final b a(g gVar) {
            this.n = gVar.a();
            return this;
        }

        public final b a(e eVar) {
            this.o = eVar.a();
            return this;
        }

        public final b a(c cVar) {
            this.p = cVar.a();
            return this;
        }

        public final b a(f fVar) {
            this.q = fVar.a();
            return this;
        }

        public final b a(EnumC0047a enumC0047a) {
            this.r = enumC0047a.a();
            return this;
        }

        public final b d(String str) {
            this.s = str;
            return this;
        }

        public final a a() {
            if (this.d == null) {
                this.d = "default";
            }
            synchronized (a.g) {
                Iterator it = a.g.iterator();
                while (it.hasNext()) {
                    if (((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite")).equals(this.d)) {
                        return null;
                    }
                }
                a.g.add(this.d);
                if (this.e == null) {
                    this.e = com.apm.insight.log.c.c(this.f756a).getAbsolutePath();
                }
                if (this.i == null) {
                    this.i = com.apm.insight.log.c.d(this.f756a);
                }
                if (this.l == null) {
                    this.l = com.apm.insight.log.c.b(this.f756a);
                }
                int i = (this.j / 4096) << 12;
                this.j = i;
                int i2 = (this.k / 4096) << 12;
                this.k = i2;
                if (i < 4096) {
                    this.j = 4096;
                }
                int i3 = this.j;
                if (i2 < (i3 << 1)) {
                    this.k = i3 << 1;
                }
                return new a(this.f756a, this.f757b, this.f758c, this.d, this.e, this.f, this.g, this.h, this.i, i3, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s);
            }
        }
    }
}
