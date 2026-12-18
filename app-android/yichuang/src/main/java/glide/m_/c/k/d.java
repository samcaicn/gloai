package glide.m_.c.k;

import java.util.List;

/* compiled from: DecoderResult.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class d {
    public final byte[] a;
    public int b;
    public final String c;
    public final List<byte[]> d;
    public final String e;

    /* renamed from: f, reason: collision with root package name */
    public Object f325f;
    public final int g;
    public final int h;

    public d(byte[] bArr, String str, List<byte[]> list, String str2) {
        this(bArr, str, list, str2, -1, -1);
    }

    public List<byte[]> a() {
        return this.d;
    }

    public String b() {
        return this.e;
    }

    public int c() {
        return this.b;
    }

    public Object d() {
        return this.f325f;
    }

    public byte[] e() {
        return this.a;
    }

    public int f() {
        return this.g;
    }

    public int g() {
        return this.h;
    }

    public String h() {
        return this.c;
    }

    public boolean i() {
        return this.g >= 0 && this.h >= 0;
    }

    public void j(Integer num) {
    }

    public void k(Integer num) {
    }

    public void l(int i) {
        this.b = i;
    }

    public void m(Object obj) {
        this.f325f = obj;
    }

    public d(byte[] bArr, String str, List<byte[]> list, String str2, int i, int i2) {
        this.a = bArr;
        this.b = bArr == null ? 0 : bArr.length * 8;
        this.c = str;
        this.d = list;
        this.e = str2;
        this.g = i2;
        this.h = i;
    }
}
