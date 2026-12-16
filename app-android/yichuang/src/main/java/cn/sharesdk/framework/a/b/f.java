package cn.sharesdk.framework.a.b;

import cn.sharesdk.onekeyshare.BuildConfig;

/* compiled from: DemoEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class f extends e {

    /* renamed from: d, reason: collision with root package name */
    private static int f99d;
    private static long o;
    public String a;
    public int b;

    /* renamed from: c, reason: collision with root package name */
    public String f100c = BuildConfig.FLAVOR;

    @Override // cn.sharesdk.framework.a.b.e
    public String a() {
        return "[EVT]";
    }

    @Override // cn.sharesdk.framework.a.b.e
    public void a(long j) {
        o = j;
    }

    @Override // cn.sharesdk.framework.a.b.e
    public int b() {
        return 5000;
    }

    @Override // cn.sharesdk.framework.a.b.e
    public int c() {
        return 30;
    }

    @Override // cn.sharesdk.framework.a.b.e
    public long d() {
        return f99d;
    }

    @Override // cn.sharesdk.framework.a.b.e
    public long e() {
        return o;
    }

    @Override // cn.sharesdk.framework.a.b.e
    public void f() {
        f99d++;
    }

    @Override // cn.sharesdk.framework.a.b.e
    public String toString() {
        return super.toString() + '|' + this.a + '|' + this.b + '|' + this.f100c;
    }
}
