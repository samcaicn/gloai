package com.a.a.a.b;

/* compiled from: DimensionStatus.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f469a;

    /* renamed from: b, reason: collision with root package name */
    public static final a f470b;

    /* renamed from: c, reason: collision with root package name */
    public static final a f471c;
    public static final a d;
    public static final a e;
    public static final a f;
    public static final a g;
    public static final a h;
    public static final a i;
    public static final a j;
    public static final a k;
    public static final a l;
    public static final a[] o;
    public final int m;
    public final boolean n;

    static {
        a aVar = new a(0, false);
        f469a = aVar;
        a aVar2 = new a(1, true);
        f470b = aVar2;
        a aVar3 = new a(2, false);
        f471c = aVar3;
        a aVar4 = new a(3, true);
        d = aVar4;
        a aVar5 = new a(4, false);
        e = aVar5;
        a aVar6 = new a(5, true);
        f = aVar6;
        a aVar7 = new a(6, false);
        g = aVar7;
        a aVar8 = new a(7, true);
        h = aVar8;
        a aVar9 = new a(8, false);
        i = aVar9;
        a aVar10 = new a(9, true);
        j = aVar10;
        a aVar11 = new a(10, false);
        k = aVar11;
        a aVar12 = new a(10, true);
        l = aVar12;
        o = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, aVar12};
    }

    private a(int i2, boolean z) {
        this.m = i2;
        this.n = z;
    }

    public a a() {
        if (!this.n) {
            return this;
        }
        a aVar = o[this.m - 1];
        return !aVar.n ? aVar : f469a;
    }

    public a b() {
        return !this.n ? o[this.m + 1] : this;
    }

    public boolean a(a aVar) {
        int i2 = this.m;
        int i3 = aVar.m;
        return i2 < i3 || ((!this.n || j == this) && i2 == i3);
    }
}
