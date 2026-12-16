package com.ss.android.ugc.aweme.live.alphaplayer.c;

import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.Arrays;
import java.util.Map;

/* compiled from: DataSource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    private b b;
    private b c;

    /* renamed from: e, reason: collision with root package name */
    private String f245e;

    /* renamed from: f, reason: collision with root package name */
    private long f246f;
    private boolean a = false;

    /* renamed from: d, reason: collision with root package name */
    private boolean f244d = false;

    /* renamed from: g, reason: collision with root package name */
    private boolean f247g = true;

    /* compiled from: DataSource.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum d {
        ScaleToFill(0),
        ScaleAspectFitCenter(1),
        ScaleAspectFill(2),
        TopFill(3),
        BottomFill(4),
        LeftFill(5),
        RightFill(6),
        TopFit(7),
        BottomFit(8),
        LeftFit(9),
        RightFit(10);

        int l;

        public static d valueOf(String str) {
            return (d) ZeusTransformUtils.preCheckCast(Enum.valueOf(d.class, str), d.class, "com.byted.broadcast.lite");
        }

        d(int i) {
            this.l = i;
        }

        public static d a(int i) {
            switch (i) {
                case 0:
                    return ScaleToFill;
                case 1:
                    return ScaleAspectFitCenter;
                case 2:
                    return ScaleAspectFill;
                case 3:
                    return TopFill;
                case 4:
                    return BottomFill;
                case 5:
                    return LeftFill;
                case 6:
                    return RightFill;
                case 7:
                    return TopFit;
                case 8:
                    return BottomFit;
                case 9:
                    return LeftFit;
                case 10:
                    return RightFit;
                default:
                    return ScaleAspectFill;
            }
        }
    }

    public a a(b bVar) {
        this.b = bVar;
        f();
        return this;
    }

    public a b(b bVar) {
        this.c = bVar;
        f();
        return this;
    }

    public a a(boolean z) {
        this.f244d = z;
        return this;
    }

    public boolean a() {
        return this.f244d;
    }

    public boolean b() {
        return this.f247g;
    }

    private void f() {
        this.a = c(this.b);
    }

    private boolean c(b bVar) {
        if (bVar == null) {
            this.f245e = "dataInfo is null.";
            return false;
        }
        if (TextUtils.isEmpty(bVar.a)) {
            this.f245e = "dataPath is empty.";
            return false;
        }
        if (!new File(bVar.a).exists()) {
            this.f245e = "dataPath is not exist, path: " + bVar.a;
            return false;
        }
        if (bVar.j <= 0) {
            return true;
        }
        if (bVar.f249d == null || bVar.f250e == null) {
            this.f245e = "area is empty";
            return false;
        }
        if (!bVar.f249d.d() || !bVar.f250e.d()) {
            this.f245e = "area is invalid";
            return false;
        }
        if (bVar.f251f <= 0 || bVar.f252g <= 0) {
            this.f245e = "video size is wrong";
            return false;
        }
        if (bVar.h <= 0 || bVar.i <= 0) {
            this.f245e = "actual size is wrong";
            return false;
        }
        if (bVar.f250e.a() == bVar.h && bVar.f250e.b() == bVar.i) {
            return true;
        }
        this.f245e = "rgb area is not equal to actual size";
        return false;
    }

    public b a(int i) {
        return 1 == i ? this.b : this.c;
    }

    public boolean c() {
        return this.a;
    }

    public String d() {
        return this.f245e;
    }

    public a a(long j) {
        this.f246f = j;
        return this;
    }

    public long e() {
        return this.f246f;
    }

    /* compiled from: DataSource.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class b {
        private String a;
        private d b = d.ScaleAspectFill;
        private int c;

        /* renamed from: d, reason: collision with root package name */
        private C0011a f249d;

        /* renamed from: e, reason: collision with root package name */
        private C0011a f250e;

        /* renamed from: f, reason: collision with root package name */
        private int f251f;

        /* renamed from: g, reason: collision with root package name */
        private int f252g;
        private int h;
        private int i;
        private int j;
        private Map<String, Map<String, c>> k;

        public b(String str) {
            this.a = str;
        }

        public b a(int i) {
            this.b = d.a(i);
            return this;
        }

        public String a() {
            return this.a;
        }

        public d b() {
            return this.b;
        }

        public int c() {
            return this.j;
        }

        public b b(int i) {
            this.j = i;
            return this;
        }

        public int d() {
            return this.c;
        }

        public C0011a e() {
            return this.f249d;
        }

        public b a(int[] iArr) {
            if (iArr != null && iArr.length == 4) {
                this.f249d = new C0011a(iArr);
            }
            return this;
        }

        public C0011a f() {
            return this.f250e;
        }

        public b b(int[] iArr) {
            if (iArr != null && iArr.length == 4) {
                this.f250e = new C0011a(iArr);
            }
            return this;
        }

        public int g() {
            return this.f251f;
        }

        public b c(int i) {
            this.f251f = i;
            return this;
        }

        public int h() {
            return this.f252g;
        }

        public b d(int i) {
            this.f252g = i;
            return this;
        }

        public int i() {
            return this.h;
        }

        public b e(int i) {
            this.h = i;
            return this;
        }

        public int j() {
            return this.i;
        }

        public b f(int i) {
            this.i = i;
            return this;
        }

        public Map<String, Map<String, c>> k() {
            return this.k;
        }

        public boolean l() {
            return (this.j != 1 || this.f250e == null || this.f249d == null) ? false : true;
        }

        public boolean m() {
            Map<String, Map<String, c>> map;
            return (this.j != 1 || (map = this.k) == null || map.isEmpty()) ? false : true;
        }
    }

    /* compiled from: DataSource.java */
    /* renamed from: com.ss.android.ugc.aweme.live.alphaplayer.c.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class C0011a {
        public float a;
        public float b;
        public float c;

        /* renamed from: d, reason: collision with root package name */
        public float f248d;

        public C0011a() {
        }

        public C0011a(int[] iArr) {
            this(iArr[0], iArr[1], iArr[0] + iArr[2], iArr[1] + iArr[3]);
        }

        public C0011a(float f2, float f3, float f4, float f5) {
            this.a = f2;
            this.b = f3;
            this.c = f4;
            this.f248d = f5;
        }

        public C0011a a(float f2, float f3, float f4, float f5, float f6, float f7) {
            if (f6 != 0.0f && f7 != 0.0f) {
                this.a = f2 / f6;
                this.b = f3 / f7;
                this.c = f4 / f6;
                this.f248d = f5 / f7;
            }
            return this;
        }

        public C0011a a(int[] iArr, float f2, float f3) {
            return (f2 == 0.0f || f3 == 0.0f || iArr == null || iArr.length != 4) ? this : a(iArr[0], iArr[1], iArr[0] + iArr[2], iArr[1] + iArr[3], f2, f3);
        }

        public C0011a a(float f2, float f3) {
            return (f2 == 0.0f || f3 == 0.0f) ? this : a(this.a, this.b, this.c, this.f248d, f2, f3);
        }

        public final float a() {
            return this.c - this.a;
        }

        public final float b() {
            return this.f248d - this.b;
        }

        public void b(float f2, float f3) {
            this.a += f2;
            this.b += f3;
            this.c += f2;
            this.f248d += f3;
        }

        public void a(float f2) {
            b(f2);
            c(f2);
        }

        public void b(float f2) {
            if (f2 != 1.0f) {
                this.a *= f2;
                this.c *= f2;
            }
        }

        public void c(float f2) {
            if (f2 != 1.0f) {
                this.b *= f2;
                this.f248d *= f2;
            }
        }

        public void c() {
            this.b = -this.b;
            this.f248d = -this.f248d;
        }

        public C0011a a(int[] iArr) {
            this.a = iArr[0];
            this.b = iArr[1];
            this.c = iArr[0] + iArr[2];
            this.f248d = iArr[1] + iArr[3];
            return this;
        }

        public boolean d() {
            return this.a <= this.c && this.b <= this.f248d;
        }
    }

    /* compiled from: DataSource.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class c {
        public int a;
        public int b;
        public int[] c;

        /* renamed from: d, reason: collision with root package name */
        public int[] f253d;

        public boolean a() {
            int[] iArr;
            int[] iArr2;
            int i = this.a;
            if (i != 0 && i != 1) {
                return false;
            }
            int i2 = this.b;
            return (i2 == 0 || i2 == 1) && (iArr = this.c) != null && iArr.length == 4 && (iArr2 = this.f253d) != null && iArr2.length == 4;
        }

        public String toString() {
            return "Element{type=" + this.a + ", fitType=" + this.b + ", sourceFrame=" + Arrays.toString(this.c) + ", renderFrame=" + Arrays.toString(this.f253d) + '}';
        }
    }
}
