package cn.sharesdk.framework.a.b;

/* compiled from: ApiEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a extends e {

    /* renamed from: c, reason: collision with root package name */
    private static int f93c;

    /* renamed from: d, reason: collision with root package name */
    private static long f94d;
    public int a;
    public String b;

    @Override // cn.sharesdk.framework.a.b.e
    public String a() {
        return "[API]";
    }

    @Override // cn.sharesdk.framework.a.b.e
    public void a(long j) {
        f94d = j;
    }

    @Override // cn.sharesdk.framework.a.b.e
    public int b() {
        return 5000;
    }

    @Override // cn.sharesdk.framework.a.b.e
    public int c() {
        return 50;
    }

    @Override // cn.sharesdk.framework.a.b.e
    public long d() {
        return f93c;
    }

    @Override // cn.sharesdk.framework.a.b.e
    public long e() {
        return f94d;
    }

    @Override // cn.sharesdk.framework.a.b.e
    public void f() {
        f93c++;
    }

    @Override // cn.sharesdk.framework.a.b.e
    public String toString() {
        return super.toString() + '|' + this.a + '|' + this.b;
    }
}
